package com.troyandev.retail.test.api.assertions;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.assertj.core.api.AbstractBooleanAssert;
import org.assertj.core.api.ListAssert;
import org.assertj.core.api.ObjectAssert;

import io.jsonwebtoken.io.DeserializationException;
import io.restassured.response.ExtractableResponse;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class ExtractableResponseAssert {

  private ExtractableResponse<?> response;

  ExtractableResponseAssert(ExtractableResponse<?> extractableResponse) {
    this.response = extractableResponse;
  }

  public <T> T get(Class<T> clazz) {
    try {
      String json = response.asString();
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.registerModule(new JavaTimeModule());
      return objectMapper.readValue(json, clazz);
    } catch (JsonProcessingException e) {
      throw new DeserializationException(
          "Can't get " + clazz.getCanonicalName() + " from response", e);
    }
  }

  public <T> ObjectAssert<T> as(Class<T> clazz) {
    return assertThat(get(clazz));
  }

  public Boolean getBoolean() {
    try {
      String json = response.asString();
      ObjectMapper objectMapper = new ObjectMapper();
      return objectMapper.readValue(json, Boolean.class);
    } catch (JsonProcessingException e) {
      throw new DeserializationException(
          "Can't get " + Boolean.class.getCanonicalName() + " from response", e);
    }
  }

  public AbstractBooleanAssert<?> asBoolean() {
    return assertThat(getBoolean());
  }

  @SuppressWarnings("unchecked")
  public <T> List<T> getListOf(Class<T> clazz) {
    try {

      String json = response.asString();

      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.registerModule(new JavaTimeModule());
      CollectionType collectionType =
          TypeFactory.defaultInstance().constructCollectionType(List.class, clazz);

      return (List<T>) objectMapper.readValue(json, collectionType);
    } catch (JsonProcessingException e) {
      throw new DeserializationException(
          "Can't get List of " + clazz.getCanonicalName() + " from response", e);
    }
  }

  public <T> ListAssert<T> asListOf(Class<T> clazz) {
    return assertThat(getListOf(clazz));
  }
}
