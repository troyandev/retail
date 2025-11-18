package com.troyandev.retail.config;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.FORBIDDEN;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;
import static org.springframework.http.HttpStatus.PAYLOAD_TOO_LARGE;
import static org.springframework.http.HttpStatus.UNAUTHORIZED;

import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.List;

import jakarta.validation.ValidationException;

import org.springframework.context.MessageSourceResolvable;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.orm.jpa.JpaOptimisticLockingFailureException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AccountStatusException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.security.SignatureException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

  @ExceptionHandler(Exception.class)
  ProblemDetail handleSecurityException(Exception exception) {

    return switch (exception) {
      // Authorization
      case BadCredentialsException e ->
          createProblemDetail(UNAUTHORIZED, "The username or password is incorrect", e);
      case SignatureException e ->
          createProblemDetail(UNAUTHORIZED, "The JWT signature is invalid", e);

      // Authentication
      case AccountStatusException e -> createProblemDetail(FORBIDDEN, "The account is locked", e);
      case AccessDeniedException e ->
          createProblemDetail(FORBIDDEN, "You are not authorized to access this resource", e);
      case ExpiredJwtException e -> createProblemDetail(FORBIDDEN, "The JWT token has expired", e);

      // Payload size
      case MaxUploadSizeExceededException e ->
          createProblemDetail(PAYLOAD_TOO_LARGE, "Payload Too Large", e);

      // Cuncurrent modification
      case JpaOptimisticLockingFailureException e ->
          createProblemDetail(CONFLICT, "Cuncurrent modification exception", e);

      // Validation
      case MethodArgumentNotValidException e ->
          createProblemDetail(BAD_REQUEST, "Syntactic validation failed", e);
      case HandlerMethodValidationException e ->
          createProblemDetail(BAD_REQUEST, "Syntactic validation failed", e, getDetails(e));

      case ValidationException e -> createProblemDetail(CONFLICT, "Validataion failed", e);

      default -> {
        log.error("Internal server error", exception);
        yield createProblemDetail(INTERNAL_SERVER_ERROR, "Internal server error", exception);
      }
    };
  }

  private List<String> getDetails(HandlerMethodValidationException ex) {
    return ex.getAllErrors().stream().map(MessageSourceResolvable::toString).toList();
  }

  private ProblemDetail createProblemDetail(
      HttpStatusCode status, String description, Exception exception, List<String> errors) {

    ProblemDetail errorDetail = ProblemDetail.forStatusAndDetail(status, exception.getMessage());

    errorDetail.setProperty("description", description);

    for (int i = 0; i < errors.size(); i++) {
      errorDetail.setProperty("error-" + i, errors.get(i));
    }

    log.debug(errorDetail.toString());
    return errorDetail;
  }

  private ProblemDetail createProblemDetail(
      HttpStatusCode status, String description, Exception exception) {
    return createProblemDetail(status, description, exception, Collections.emptyList());
  }
}
