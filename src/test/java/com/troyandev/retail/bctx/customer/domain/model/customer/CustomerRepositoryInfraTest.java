package com.troyandev.retail.bctx.customer.domain.model.customer;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerAddressId;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerEmail;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerId;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerName;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerPhoneNumber;
import com.troyandev.retail.test.infra.AbstractInfraTest;

class CustomerRepositoryInfraTest extends AbstractInfraTest {

  @Autowired private CustomerRepository customerRepository;

  @Test
  @Sql("update-customers.sql")
  void shouldReturnCustomer_whenFindById_givenId() {
    // given
    CustomerId givenCustomerId = new CustomerId(1);

    Customer expectedCustomer =
        Customer.builder()
            .id(new CustomerId(1))
            .name(new CustomerName("User"))
            .email(new CustomerEmail("test@gmail.com"))
            .phoneNumber(new CustomerPhoneNumber(1111111))
            .addressId(new CustomerAddressId(1))
            .build();

    // when
    Customer actual = customerRepository.findById(givenCustomerId);

    // then
    assertThat(actual)
        .usingRecursiveComparison()
        .ignoringFields("version", "auditMetaData")
        .isEqualTo(expectedCustomer);
  }

  @Test
  @Sql("read-customer-by-email.sql")
  void shouldReturnCustomerTestUserId_whenGetCustomerByEmail_givenEmail() {
    // given
    CustomerEmail givenEmail = new CustomerEmail("test@gmail.com");

    CustomerId expectedCustomerId = new CustomerId(1);

    // when
    CustomerId actual = customerRepository.getCustomerIdByEmail(givenEmail);

    // then
    assertThat(actual).isEqualTo(expectedCustomerId);
    // MUT not contains:
    // id = 2 because email != test@gmail.com
  }

  @Test
  @Sql("read-customer-by-email.sql")
  void shouldReturnTrue_whenExists_givenExistingCustomerEmail() {
    // given
    CustomerEmail givenEmail = new CustomerEmail("test@gmail.com");

    // when
    Boolean actual = customerRepository.exists(givenEmail);

    // then
    assertThat(actual).isTrue();
  }

  @Test
  @Sql("read-customer-by-email.sql")
  void shouldReturnFalse_whenExists_givenNotExistingCustomerEmail() {
    // given
    CustomerEmail givenEmail = new CustomerEmail("test.not.exists@gmail.com");

    // when
    Boolean actual = customerRepository.exists(givenEmail);

    // then
    assertThat(actual).isFalse();
  }
}
