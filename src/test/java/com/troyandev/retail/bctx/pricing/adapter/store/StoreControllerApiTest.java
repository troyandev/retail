package com.troyandev.retail.bctx.pricing.adapter.store;

import static com.troyandev.retail.test.api.assertions.ResponseAssert.assertThat;

import java.math.BigDecimal;
import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.jdbc.Sql;

import io.restassured.response.Response;

import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCity;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressCountry;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLatitude;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine1;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLine2;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLocation;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressLongitude;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressPostalCode;
import com.troyandev.retail.bctx.pricing.application.store.StoreAdressVendorCreationRequest;
import com.troyandev.retail.bctx.pricing.application.store.StoreAppComposite;
import com.troyandev.retail.bctx.pricing.application.store.StoreUpdateRequest;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreCreationComposite;
import com.troyandev.retail.bctx.pricing.domain.model.store.Store;
import com.troyandev.retail.bctx.pricing.domain.model.store.StoreRepository;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreActive;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreAddressId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreDescription;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StorePhoneNumber;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreType;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorCreationComposite;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorName;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorPhoneNumber;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;
import com.troyandev.retail.test.api.AbstractApiTest;

import javax.inject.Inject;

class StoreControllerApiTest extends AbstractApiTest {

  @Inject private StoreRepository storeRepository;

  @Sql("read-store.sql")
  @Test
  void shouldReturnStores_whenListAllStores_givenNothing() {
    // given
    AddressProjection expectedAddressComposite =
        AddressProjection.builder()
            .id(new AddressId(1))
            .postalCode(new AddressPostalCode("50-266"))
            .city(new AddressCity("Wroclaw"))
            .country(new AddressCountry("Poland"))
            .addressLine1(new AddressLine1("wyspa Słodowa"))
            .addressLine2(new AddressLine2("7"))
            .location(
                new AddressLocation(
                    new AddressLatitude(new BigDecimal("51.11614")),
                    new AddressLongitude(new BigDecimal("52.99024"))))
            .build();

    StoreAppComposite expected =
        StoreAppComposite.builder()
            .id(new StoreId(1))
            .name(new StoreName("stall"))
            .description(new StoreDescription("Stall description"))
            .vendorId(new VendorId(1))
            .vendorName(new VendorName("vendor"))
            .vendorEmail(new VendorEmail("vendor@gmail.com"))
            .vendorPhoneNumber(new VendorPhoneNumber(1111111))
            .storeAddress(expectedAddressComposite)
            .phoneNumber(new StorePhoneNumber(123456789))
            .active(new StoreActive(true))
            .version(new EntityVersion(1))
            .imageKey(new ImageKey("12345123451-12345123451-12345123451"))
            .imageUrl(new ImageUrl("https://test.image.url"))
            .type(StoreType.PRIVATE)
            .build();

    StoreAppComposite expected1 =
        StoreAppComposite.builder()
            .id(new StoreId(2))
            .name(new StoreName("stall1"))
            .description(new StoreDescription("Stall1 description"))
            .vendorId(new VendorId(2))
            .vendorName(new VendorName("vendor1"))
            .vendorEmail(new VendorEmail("vendor1@gmail.com"))
            .vendorPhoneNumber(new VendorPhoneNumber(1111111))
            .storeAddress(expectedAddressComposite)
            .phoneNumber(new StorePhoneNumber(123456781))
            .active(new StoreActive(true))
            .version(new EntityVersion(1))
            .imageKey(new ImageKey("12345123451-12345123451-12345123452"))
            .imageUrl(new ImageUrl("https://test.image.url"))
            .type(StoreType.PRIVATE)
            .build();

    List<StoreAppComposite> expectedStores = List.of(expected, expected1);

    // when
    Response actual = api().get("/stores");

    // then
    assertThat(actual)
        .ok()
        .asListOf(StoreAppComposite.class)
        .usingRecursiveComparison()
        .isEqualTo(expectedStores);
  }

  /**
   * Tests the endpoint for listing all stores by vendor ID.
   *
   * @see StoreController#listAll(StoreVendorId)
   */
  @Sql("read-store.sql")
  @Test
  void shouldReturnStores_whenListStores_givenVendorId() {
    // given
    AddressProjection expectedAddressComposite =
        AddressProjection.builder()
            .id(new AddressId(1))
            .postalCode(new AddressPostalCode("50-266"))
            .city(new AddressCity("Wroclaw"))
            .country(new AddressCountry("Poland"))
            .addressLine1(new AddressLine1("wyspa Słodowa"))
            .addressLine2(new AddressLine2("7"))
            .location(
                new AddressLocation(
                    new AddressLatitude(new BigDecimal("51.11614")),
                    new AddressLongitude(new BigDecimal("52.99024"))))
            .build();

    StoreAppComposite expected =
        StoreAppComposite.builder()
            .id(new StoreId(1))
            .name(new StoreName("stall"))
            .description(new StoreDescription("Stall description"))
            .vendorId(new VendorId(1))
            .vendorName(new VendorName("vendor"))
            .vendorEmail(new VendorEmail("vendor@gmail.com"))
            .vendorPhoneNumber(new VendorPhoneNumber(1111111))
            .storeAddress(expectedAddressComposite)
            .phoneNumber(new StorePhoneNumber(123456789))
            .version(new EntityVersion(1))
            .active(new StoreActive(true))
            .imageUrl(new ImageUrl("https://test.image.url"))
            .imageKey(new ImageKey("12345123451-12345123451-12345123451"))
            .type(StoreType.PRIVATE)
            .build();

    StoreVendorId givenVendorId = new StoreVendorId(1);

    List<StoreAppComposite> expectedStores = List.of(expected);

    // when
    Response actual = api().param("vendor-id", givenVendorId).get("/stores");

    // then
    assertThat(actual)
        .ok()
        .asListOf(StoreAppComposite.class)
        .usingRecursiveComparison()
        .isEqualTo(expectedStores);
  }

  @Test
  void shouldCreateStore_whenCreateStore_givenStoreAdressVendorCreationComposite() {

    // given
    StoreAdressVendorCreationRequest givenRequest =
        new StoreAdressVendorCreationRequest(
            new StoreCreationComposite(
                new StoreName("Test Stall"),
                new StoreDescription("Test Description"),
                new StoreActive(true),
                new ImageKey(),
                new StorePhoneNumber(123_456_789),
                StoreType.PRIVATE),
            new AddressCreationComposite(
                new AddressCountry("Poland"),
                new AddressCity("Warsaw"),
                new AddressPostalCode("12-345"),
                new AddressLine1("Bluszczańska 61"),
                new AddressLine2("lokal U3"),
                new AddressLocation(
                    new AddressLatitude(new BigDecimal("51.11515831362978")),
                    new AddressLongitude(new BigDecimal("17.019320633572033")))),
            new VendorCreationComposite(
                new VendorName("Test Vendor Name"),
                new VendorPhoneNumber(123_456_789),
                new VendorEmail("test@mail.com")));

    // when
    Response actual = api().body(givenRequest).post("/stores");

    // then
    assertThat(actual).ok().as(StoreId.class).extracting(StoreId::value).isNotNull();
  }

  @Test
  @Sql("read-store.sql")
  void shouldUpdateStore_whenUpdateStore_givenStoreUpdateRequestAndStoreId() {
    // given
    StoreId givenStoreId = new StoreId(1);
    StoreUpdateRequest givenRequest =
        new StoreUpdateRequest(
            new StoreName("Updated Stall"),
            new StoreDescription("Updated Description"),
            new StorePhoneNumber(123_456_789),
            new EntityVersion(1),
            new StoreActive(false),
            new ImageKey("12345123451-12345123451-123451234511"),
            StoreType.POPUP);

    Store expectedStore =
        Store.builder()
            .id(givenStoreId)
            .name(new StoreName("Updated Stall"))
            .addressId(new StoreAddressId(1))
            .description(new StoreDescription("Updated Description"))
            .phoneNumber(new StorePhoneNumber(123_456_789))
            .imageKey(new ImageKey("12345123451-12345123451-123451234511"))
            .active(new StoreActive(false))
            .vendorId(new StoreVendorId(1))
            .type(StoreType.POPUP)
            .build();

    // when
    Response actual = api().pathParam("id", givenStoreId).body(givenRequest).post("/stores/{id}");
    // then
    assertThat(actual).ok();

    Store actualStore = storeRepository.findById(givenStoreId);
    Assertions.assertThat(actualStore)
        .usingRecursiveComparison()
        .ignoringFields("auditMetaData", "version")
        .isEqualTo(expectedStore);
  }
}
