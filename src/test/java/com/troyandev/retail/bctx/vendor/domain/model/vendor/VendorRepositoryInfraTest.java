package com.troyandev.retail.bctx.vendor.domain.model.vendor;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorName;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorPhoneNumber;
import com.troyandev.retail.test.infra.AbstractInfraTest;

class VendorRepositoryInfraTest extends AbstractInfraTest {

  @Autowired private VendorRepository vendorRepository;

  @Test
  @Sql("update-vendor.sql")
  void shouldReturnVendor_whenFindById_givenId() {
    // given
    VendorId givenVendorId = new VendorId(1);
    Vendor expectedVendor =
        Vendor.builder()
            .id(givenVendorId)
            .name(new VendorName("vendor"))
            .phoneNumber(new VendorPhoneNumber(1111111))
            .email(new VendorEmail("vendor@gmail.com"))
            .build();

    // when
    Vendor actual = vendorRepository.findById(givenVendorId);

    // then
    assertThat(actual)
        .usingRecursiveComparison()
        .ignoringFields("version", "auditMetaData")
        .isEqualTo(expectedVendor);
  }

  @Test
  @Sql("read-vendor-by-email.sql")
  void shouldReturnVendorId_whenGetVendorIdByEmail_givenVendorEmail() {
    // given
    VendorEmail givenVendorEmail = new VendorEmail("vendor@gmail.com");
    VendorId expectedVendorId = new VendorId(1);

    // when
    VendorId actual = vendorRepository.getVendorIdByEmail(givenVendorEmail);

    // then
    assertThat(actual).isEqualTo(expectedVendorId);
  }

  @Test
  @Sql("read-vendor-by-email.sql")
  void shouldReturnTrue_whenExists_givenVendorEmail() {
    // given
    VendorEmail givenExistingVendorEmail = new VendorEmail("vendor@gmail.com");

    // when
    boolean actual = vendorRepository.exists(givenExistingVendorEmail);

    // then
    assertThat(actual).isTrue();
  }

  @Test
  @Sql("read-vendor-by-email.sql")
  void shouldReturnFalse_whenExists_givenVendorEmail() {
    // given
    VendorEmail givenNotExistingVendorEmail = new VendorEmail("not_exists@gmail.com");

    // when
    boolean actual = vendorRepository.exists(givenNotExistingVendorEmail);

    // then
    assertThat(actual).isFalse();
  }
}
