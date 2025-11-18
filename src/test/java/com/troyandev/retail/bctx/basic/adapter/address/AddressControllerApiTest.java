package com.troyandev.retail.bctx.basic.adapter.address;

import static com.troyandev.retail.test.api.assertions.ResponseAssert.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.test.context.jdbc.Sql;

import io.restassured.response.Response;

import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCity;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCountry;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLatitude;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine1;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine2;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLocation;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLongitude;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressPostalCode;
import com.troyandev.retail.test.api.AbstractApiTest;

class AddressControllerApiTest extends AbstractApiTest {

  /**
   * This test verifies that an address can be created when a valid.
   *
   * @see AddressController#addAddress(AddressCreationComposite)
   */
  @Test
  void shouldCreatAddress_whenAddAddress_givenAddressCreationComposite() {
    // given
    AddressCreationComposite givenAddressCreationComposite =
        new AddressCreationComposite(
            new AddressCountry("Poland"),
            new AddressCity("Warsaw"),
            new AddressPostalCode("12-345"),
            new AddressLine1("Bluszczańska 61"),
            new AddressLine2("lokal U3"),
            new AddressLocation(
                new AddressLatitude(new BigDecimal("52.20890")),
                new AddressLongitude(new BigDecimal("21.06631"))));

    // when
    Response actual = api().body(givenAddressCreationComposite).post("/address");

    // then
    assertThat(actual).ok().as(AddressId.class).extracting(AddressId::value).isNotNull();
  }

  /**
   * This test verifies that an address can be created when a valid.
   *
   * @see AddressController#addAddress(AddressCreationComposite)
   */
  @Test
  void shouldCreatAddress_whenAddAddress_givenAddressCreationCompositeWithoutLocation() {
    // given
    AddressCreationComposite givenAddressCreationComposite =
        new AddressCreationComposite(
            new AddressCountry("Poland"),
            new AddressCity("Warsaw"),
            new AddressPostalCode("12-345"),
            new AddressLine1("Bluszczańska 61"),
            new AddressLine2("lokal U3"));

    // when
    Response actual = api().body(givenAddressCreationComposite).post("/address");

    // then
    assertThat(actual).ok().as(AddressId.class).extracting(AddressId::value).isNotNull();
  }

  /**
   * This test verifies that an address can be retrieved by its ID.
   *
   * @see AddressController#exists(AddressId)
   */
  @Sql("insert-address.sql")
  @Test
  void shouldReturnTrue_whenExists_givenExistingAddressId() {
    // given
    AddressId givenExistingAddressId = new AddressId(1);

    // when
    Response actual = api().get("/address/{id}/exists", givenExistingAddressId);

    // then
    assertThat(actual).ok().asBoolean().isTrue();
  }

  /**
   * This test verifies that the method returns false when the address ID does not exist.
   *
   * @see AddressController#exists(AddressId)
   */
  @Sql("insert-address.sql")
  @Test
  void shouldReturnFalse_whenExists_givenNotExistingAddressId() {
    // given
    AddressId givenNotExistingAddressId = new AddressId(2);

    // when
    Response actual = api().get("/address/{id}/exists", givenNotExistingAddressId);

    // then
    assertThat(actual).ok().asBoolean().isFalse();
  }
}
