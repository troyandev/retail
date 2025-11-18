package com.troyandev.retail.bctx.customer.adapter.customer;

import static com.troyandev.retail.test.api.assertions.ResponseAssert.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.test.context.jdbc.Sql;

import io.restassured.response.Response;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCity;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCountry;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLatitude;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine1;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine2;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLocation;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLongitude;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressPostalCode;
import com.troyandev.retail.bctx.customer.application.composite.CustomerCreationForCurrentUserComposite;
import com.troyandev.retail.bctx.customer.domain.composite.CustomerCreationComposite;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerAddressId;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerEmail;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerId;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerName;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerPhoneNumber;
import com.troyandev.retail.test.api.AbstractApiTest;
import com.troyandev.retail.test.api.TestUser;
import com.troyandev.retail.test.api.assertions.ResponseAssert;

class CustomerControllerApiTest extends AbstractApiTest {

  /**
   * This test verifies that the endpoint for retrieving customers works correctly.
   *
   * @see CustomerController#getCustomers()
   */
  @Test
  @Sql("update-customers.sql")
  void shouldReturnCustomers_whenGetCustomers_givenNothing() {
    // given

    // when
    Response actual = api().get("/customers");

    // then

    ResponseAssert.assertThat(actual).ok();
  }

  /**
   * This test verifies that the endpoint for creating a customer works correctly.
   *
   * @throws JsonProcessingException if there is an error processing JSON
   * @see CustomerController#addCustomer(CustomerCreationComposite)
   */
  @Test
  @Sql("insert-address.sql")
  void shouldCreateCustomer_whenAddCustomer_givenCustomer() {
    // given
    CustomerCreationComposite customer =
        new CustomerCreationComposite(
            new CustomerName("Test customer"), new CustomerPhoneNumber(12345),
            new CustomerEmail("test@mail.com"), new CustomerAddressId(1));

    // when
    Response actual = api().body(customer).post("/customers");

    // then
    assertThat(actual).ok().as(CustomerId.class).extracting(CustomerId::value).isNotNull();
  }

  /**
   * This test verifies that the endpoint for creating a customer throws a validation exception.
   *
   * @see CustomerController#addCustomer(CustomerCreationComposite)
   */
  @Test
  @Sql("insert-address.sql")
  void shouldThrowValidationException_whenAddCustomer_givenCustomerWithNotExistingAddressId() {
    // given
    CustomerCreationComposite customer =
        new CustomerCreationComposite(
            new CustomerName("Test customer"), new CustomerPhoneNumber(12345),
            new CustomerEmail("test@mail.com"), new CustomerAddressId(2));

    // when
    Response actual = api().body(customer).post("/customers");

    // then

    assertThat(actual).conflict();
  }

  @Test
  @Sql("read-customer-by-email.sql")
  void shouldReturnCustomerId_whenGetCustomerIdByEmail_givenEmail() {
    // given
    CustomerEmail givenEmail = new CustomerEmail("test@gmail.com");
    CustomerId expectedCustomerId = new CustomerId(1);

    // when
    Response actual = api().param("email", givenEmail.value()).get("/customers/customer-id");

    // then
    ResponseAssert.assertThat(actual).ok().as(CustomerId.class).isEqualTo(expectedCustomerId);
  }

  /**
   * This test verifies that the endpoint for creating a new customer for the current user works
   * correctly. {@link
   * CustomerController#addCustomerForCurrentUser(CustomerCreationForCurrentUserComposite,
   * java.security.Principal)}
   *
   * @throws JsonProcessingException if there is an error processing JSON
   */
  @Test
  void
      shouldCreateNewCustomer_whenAddCustomerForCurrentUser_givenCustomerCreationForCurrentUserComposite() {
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

    CustomerCreationForCurrentUserComposite givenCustomerCreation =
        new CustomerCreationForCurrentUserComposite(
            new CustomerName("New customer"),
            new CustomerPhoneNumber(1234),
            givenAddressCreationComposite);

    // when

    Response actual =
        api(new TestUser("new_user@mail.com"))
            .body(givenCustomerCreation)
            .post("/customers/for-current-user");

    // then
    assertThat(actual).ok().as(CustomerId.class).isNotNull();
  }
}
