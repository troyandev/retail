package com.troyandev.retail.test.api;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;
import static org.springframework.http.HttpStatus.OK;
import static org.springframework.test.context.jdbc.SqlMergeMode.MergeMode.MERGE;

import lombok.extern.slf4j.Slf4j;

import jakarta.annotation.PostConstruct;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlMergeMode;

import io.jsonwebtoken.io.DeserializationException;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.troyandev.retail.core.application.auth.LoginUserRequest;
import com.troyandev.retail.core.domain.composite.JwtComposite;
import com.troyandev.retail.test.config.AbstractTestContainerTest;

@SpringBootTest(webEnvironment = RANDOM_PORT)
@Sql({"/com/troyandev/retail/test/clear-all-tables.sql", "/com/troyandev/retail/test/create-default-user.sql"})
@SqlMergeMode(MERGE)
@Slf4j
public abstract class AbstractApiTest extends AbstractTestContainerTest {

  @LocalServerPort
  private Integer port;

  private String jsonToken = "";

  private RequestSpecification unsecuredApi() {
    return given().contentType(JSON);
  }

  protected RequestSpecification api() {
    return unsecuredApi().headers("Authorization", "Bearer " + jsonToken);
  }

  protected RequestSpecification api(TestUser testUser) {
    return unsecuredApi().headers("Authorization",
        "Bearer " + createTestUserAndLogIn(testUser));
  }

  @BeforeEach
  void setUp() {
    jsonToken = logIn(TestUser.DEFAULT_USER);
  }

  private String createTestUserAndLogIn(TestUser testUser) {

    unsecuredApi().body(testUser.toSignUpRequest()).post("auth/signup").thenReturn();

    return logIn(testUser);
  }

  private String logIn(TestUser testUser) {
    try {
      Response thenReturn = unsecuredApi()
          .body(new LoginUserRequest(testUser.email(), testUser.password())).post("/auth/login");
      JwtComposite loginResponse = getResponseObject(thenReturn, JwtComposite.class);

      return loginResponse.token();
    } catch (DeserializationException e) {
      throw new RuntimeException("can't login with user " + testUser, e);
    }
  }

  @PostConstruct
  private void init() {
    RestAssured.baseURI = "http://localhost:" + port;
  }

  private <T> T getResponseObject(Response response, Class<T> clazz) {
    try {
      String json = response.then().statusCode(OK.value()).extract().asString();
      ObjectMapper objectMapper = new ObjectMapper();
      return objectMapper.readValue(json, clazz);
    } catch (JsonProcessingException e) {
      throw new DeserializationException("Can't get " + clazz.getCanonicalName() + " from response",
          e);
    }
  }

}
