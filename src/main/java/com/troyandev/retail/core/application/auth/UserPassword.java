package com.troyandev.retail.core.application.auth;

import jakarta.validation.constraints.NotBlank;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.domain.model.security.user.UserPasswordEncoded;

public record UserPassword(@NotBlank @JsonValue String value) {

  public UserPasswordEncoded encode(PasswordEncoder encoder) {
    return new UserPasswordEncoded(encoder.encode(value));
  }
}
