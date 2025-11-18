package com.troyandev.retail.test.api.assertions;

import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.OK;

import org.springframework.http.HttpStatus;

import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class ResponseStatusAssert {

  private final Response response;

  ResponseStatusAssert(Response response) {
    this.response = response;
  }

  public ExtractableResponseAssert ok() {
    return new ExtractableResponseAssert(checkIfStatusCodeIsOk(response.then(), OK));
  }

  private ExtractableResponse<Response> checkIfStatusCodeIsOk(
      ValidatableResponse response, HttpStatus status) {

    ExtractableResponse<Response> extractableResponse = response.extract();
    try {
      response.statusCode(status.value());
      return extractableResponse;
    } catch (AssertionError ae) {
      System.err.println(extractableResponse.asPrettyString());
      throw ae;
    }
  }

  public void conflict() {
    checkIfStatusCodeIsOk(response.then(), CONFLICT);
  }
}
