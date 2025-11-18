package com.troyandev.retail.bctx.basic.domain.model.address;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import com.troyandev.retail.bctx.basic.domain.model.address.Address.AddressBuilder;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCity;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCountry;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLatitude;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine1;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine2;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLocation;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLongitude;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressPostalCode;
import com.troyandev.retail.test.infra.AbstractInfraTest;

class AddressRepositoryInfraTest extends AbstractInfraTest {

  @Autowired private AddressRepository addressRepository;

  @Test
  void shouldSaveAddress_whenSave_givenAddress() {
    // given

    AddressBuilder addressBuilder =
        Address.builder()
            .country(new AddressCountry("Poland"))
            .city(new AddressCity("Wroclaw"))
            .postalCode(new AddressPostalCode("50-266"))
            .addressLine1(new AddressLine1("wyspa Słodowa"))
            .addressLine2(new AddressLine2("7"))
            .location(
                new AddressLocation(
                    new AddressLatitude(new BigDecimal("51.11614")),
                    new AddressLongitude(new BigDecimal("52.99024"))));

    Address givenAddress = addressBuilder.build();

    Address expectedAddress = addressBuilder.build();

    // when
    addressRepository.save(givenAddress);

    Address actual = addressRepository.findById(givenAddress.getId());

    // then
    assertThat(actual)
        .usingRecursiveComparison()
        .ignoringFields("id", "version", "auditMetaData")
        .isEqualTo(expectedAddress);
  }

  @Test
  @Sql("insert-address.sql")
  void shouldReturnTrue_whenExists_givenExistingAddressId() {

    // given
    AddressId existingAddressId = new AddressId(1);

    // when

    boolean actual = addressRepository.exists(existingAddressId);
    // then
    assertThat(actual).isTrue();
  }

  @Test
  @Sql("insert-address.sql")
  void shouldReturnFalse_whenExists_givenNotExistingAddressId() {

    // given
    AddressId notExistingAddressId = new AddressId(2);

    // when

    boolean actual = addressRepository.exists(notExistingAddressId);
    // then
    assertThat(actual).isFalse();
  }
}
