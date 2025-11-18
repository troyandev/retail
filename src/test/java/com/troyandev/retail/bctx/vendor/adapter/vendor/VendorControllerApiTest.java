package com.troyandev.retail.bctx.vendor.adapter.vendor;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.test.context.jdbc.Sql;

import io.restassured.response.Response;

import com.troyandev.retail.bctx.vendor.application.vendor.VendorUpdateProfileRequest;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorCreationComposite;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.Vendor;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.VendorRepository;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorName;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorPhoneNumber;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.security.user.User;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;
import com.troyandev.retail.core.domain.model.security.user.UserFullName;
import com.troyandev.retail.core.domain.model.security.user.UserRepository;
import com.troyandev.retail.test.api.AbstractApiTest;
import com.troyandev.retail.test.api.assertions.ResponseAssert;

import javax.inject.Inject;

class VendorControllerApiTest extends AbstractApiTest {

  @Inject private VendorRepository vendorRepository;

  @Inject private UserRepository userRepository;

  /**
   * This test verifies that a vendor can be created successfully when a valid.
   *
   * @see VendorController#addVendor(VendorCreationComposite)
   */
  @Test
  void shouldCreateVendor_whenAddVendor_givenVendorCreationComposite() {
    // given
    VendorCreationComposite givenVendorCreationComposite =
        new VendorCreationComposite(
            new VendorName("Test Vendor Name"),
            new VendorPhoneNumber(123_456_789),
            new VendorEmail("test@mail.com"));
    // when

    Response actual = api().body(givenVendorCreationComposite).post("/vendors");

    // then
    VendorId actualCustomerId = ResponseAssert.assertThat(actual).ok().get(VendorId.class);
    assertThat(actualCustomerId).isNotNull();
  }

  @Test
  @Sql("read-vendor-by-email.sql")
  void shouldReturnVendorId_whenGetVendorIdByEmail_givenEmail() {
    // given
    VendorEmail givenEmail = new VendorEmail("vendor@gmail.com");
    VendorId expectedVendorId = new VendorId(1);

    // when
    Response actual = api().param("email", givenEmail.value()).get("/vendors/vendor-id");

    // then
    VendorId actualVendorId = ResponseAssert.assertThat(actual).ok().get(VendorId.class);
    assertThat(actualVendorId).isEqualTo(expectedVendorId);
  }

  /**
   * This test verifies that a vendor profile can be updated successfully when a valid.
   *
   * @see VendorController#updateVendorDetails(VendorUpdateProfileRequest, java.security.Principal)
   */
  @Test
  @Sql("vendor-profile-update.sql")
  void shouldUpdateVendorProfile_whenUpdateVendorProfile_givenVendorProfileUpdateComposite() {
    // given

    Vendor expectedVendor =
        Vendor.builder()
            .id(new VendorId(1))
            .name(new VendorName("New vendor name"))
            .phoneNumber(new VendorPhoneNumber(123_456_789))
            .email(new VendorEmail("test@mail.com"))
            .build();

    User expectedUser =
        User.builder()
            .fullName(new UserFullName("New user full name"))
            .email(new UserEmail("test@mail.com"))
            .roles(new HashSet<>())
            .build();

    VendorUpdateProfileRequest givenVendorUpdateProfileRequest =
        new VendorUpdateProfileRequest(
            new UserFullName("New user full name"),
            new EntityVersion(1),
            new VendorName("New vendor name"),
            new VendorPhoneNumber(123_456_789),
            new EntityVersion(1));

    // when
    Response actual =
        api().body(givenVendorUpdateProfileRequest).post("vendors/for-current-user/update");
    ResponseAssert.assertThat(actual).ok();

    Vendor actualVendor = vendorRepository.findById(new VendorId(1));
    assertThat(actualVendor)
        .usingRecursiveComparison()
        .ignoringFields("auditMetaData", "version")
        .isEqualTo(expectedVendor);

    Optional<User> actualUser = userRepository.findByEmail(new UserEmail("test@mail.com"));

    assertThat(actualUser)
        .get()
        .usingRecursiveComparison()
        .ignoringFields("id", "auditMetaData", "version", "password")
        .isEqualTo(expectedUser);
  }
}
