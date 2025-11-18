package com.troyandev.retail.test.api.assertions;

import io.restassured.response.Response;

public class ResponseAssert {
  
  public static ResponseStatusAssert assertThat(Response response) {
    return new ResponseStatusAssert(response);
  }

}
