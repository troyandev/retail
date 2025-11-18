package com.troyandev.retail.bctx.pricing.adapter.product_offer;

import static com.troyandev.retail.test.api.assertions.ResponseAssert.assertThat;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.http.HttpStatus.OK;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import io.restassured.response.Response;

import com.troyandev.retail.bctx.pricing.application.composite.ProductOfferComposite;
import com.troyandev.retail.bctx.pricing.application.product_offer.ProductOfferIdWithVersionRequest;
import com.troyandev.retail.bctx.pricing.application.product_offer.SetProductOffersReadOnlyRequest;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.CreateProductOfferComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.UpdateProductOfferComposite;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.ProductOffer;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.ProductOfferRepository;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferActive;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferPrice;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductName;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferReadOnly;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.ProductUnit;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitId;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitName;
import com.troyandev.retail.bctx.pricing.domain.model.store.Store;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreActive;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreAddressId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreDescription;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreType;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductId;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorName;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;
import com.troyandev.retail.test.api.AbstractApiTest;
import com.troyandev.retail.test.api.assertions.ResponseAssert;

class ProductOfferControllerApiTest extends AbstractApiTest {

  @Autowired private ProductOfferRepository productOfferRepository;

  /**
   * Tests the retrieval of all active product offers.
   *
   * @see ProductOfferController#getProductOffers(ProductOfferActive)
   */
  @Test
  @Sql(scripts = "read-product-offers.sql")
  void shouldReturnAllActiveProductOffers_whenGetProductOffers_givenExistingProductOffers() {
    // given
    ProductOfferComposite expectedProductOffer =
        ProductOfferComposite.builder()
            .productOfferId(new ProductOfferId(1))
            .productId(new ProductOfferProductId(1))
            .productOfferDescription(new ProductOfferDescription("Product offer description"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .productName(new ProductOfferProductName("apple"))
            .price(ProductOfferPrice.of("10.00"))
            .storeId(new StoreId(1))
            .storeName(new StoreName("stall"))
            .vendorId(new VendorId(1))
            .vendorName(new VendorName("vendor"))
            .unitId(new ProductUnitId(1))
            .unitName(new ProductUnitName("kg"))
            .unitDescription(new ProductUnitDescription("Kilograms"))
            .active(ProductOfferActive.TRUE)
            .version(new EntityVersion(1))
            .readOnly(ProductOfferReadOnly.FALSE)
            .imageUrl(new ImageUrl("https://test.image.url"))
            .imageKey(new ImageKey("49198dff-d67a-4e8c-9ad4-2b6bd8432ac1"))
            .build();

    // when
    Response actual = api().get("/product-offers");

    // then
    assertThat(actual)
        .ok()
        .asListOf(ProductOfferComposite.class)
        .usingRecursiveComparison()
        .isEqualTo(List.of(expectedProductOffer));
  }

  /**
   * Tests the retrieval of all product offers, both active and inactive.
   *
   * @see ProductOfferController#getProductOffersByStoreId(ProductOfferActive)
   */
  @Test
  @Sql(scripts = "read-product-offers.sql")
  void shouldReturnAllProductOffers_whenGetProductOffers_givenExistingProductOffers() {
    // given
    ProductOfferComposite expectedActiveProductOffer =
        ProductOfferComposite.builder()
            .productOfferId(new ProductOfferId(1))
            .productId(new ProductOfferProductId(1))
            .productOfferDescription(new ProductOfferDescription("Product offer description"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .productName(new ProductOfferProductName("apple"))
            .price(ProductOfferPrice.of("10.00"))
            .storeId(new StoreId(1))
            .storeName(new StoreName("stall"))
            .vendorId(new VendorId(1))
            .vendorName(new VendorName("vendor"))
            .unitId(new ProductUnitId(1))
            .unitName(new ProductUnitName("kg"))
            .unitDescription(new ProductUnitDescription("Kilograms"))
            .active(ProductOfferActive.TRUE)
            .version(new EntityVersion(1))
            .readOnly(ProductOfferReadOnly.FALSE)
            .imageKey(new ImageKey("49198dff-d67a-4e8c-9ad4-2b6bd8432ac1"))
            .imageUrl(new ImageUrl("https://test.image.url"))
            .build();

    ProductOfferComposite expectedNotActiveProductOffer =
        ProductOfferComposite.builder()
            .productOfferId(new ProductOfferId(2))
            .productId(new ProductOfferProductId(1))
            .productOfferDescription(new ProductOfferDescription("Product offer description"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .productName(new ProductOfferProductName("apple"))
            .price(ProductOfferPrice.of("10.00"))
            .storeId(new StoreId(1))
            .storeName(new StoreName("stall"))
            .vendorId(new VendorId(1))
            .vendorName(new VendorName("vendor"))
            .unitId(new ProductUnitId(1))
            .unitName(new ProductUnitName("kg"))
            .unitDescription(new ProductUnitDescription("Kilograms"))
            .active(ProductOfferActive.FALSE)
            .version(new EntityVersion(1))
            .readOnly(ProductOfferReadOnly.FALSE)
            .build();

    List<ProductOfferComposite> expectedProductOffers =
        List.of(expectedNotActiveProductOffer, expectedActiveProductOffer);

    // when
    Response actual = api().param("active_only", ProductOfferActive.FALSE).get("/product-offers");

    // then
    assertThat(actual)
        .ok()
        .asListOf(ProductOfferComposite.class)
        .usingRecursiveComparison()
        .isEqualTo(expectedProductOffers);
  }

  /**
   * Tests the retrieval of all active product offers by product ID. {@link
   * ProductOfferController#getProductOffersByProductId(ProductOfferProductId)}
   */
  @Test
  @Sql(scripts = "read-product-offers-by-product-id.sql")
  void shouldReturnAllActiveProductOffers_whenGetProductOffers_givenProductId() {
    // given
    ProductId givenProductId = new ProductId(1);

    ProductOfferComposite expectedProductOffer =
        ProductOfferComposite.builder()
            .productOfferId(new ProductOfferId(1))
            .productId(new ProductOfferProductId(1))
            .productOfferDescription(new ProductOfferDescription("Product offer description"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .productName(new ProductOfferProductName("apple"))
            .price(ProductOfferPrice.of("10.00"))
            .vendorId(new VendorId(1))
            .storeId(new StoreId(1))
            .storeName(new StoreName("stall"))
            .vendorName(new VendorName("vendor"))
            .unitId(new ProductUnitId(1))
            .unitName(new ProductUnitName("kg"))
            .unitDescription(new ProductUnitDescription("Kilograms"))
            .active(ProductOfferActive.TRUE)
            .version(new EntityVersion(1))
            .readOnly(ProductOfferReadOnly.FALSE)
            .build();

    // when
    Response actual = api().param("product_id", givenProductId).get("/product-offers/by-product");

    // then
    assertThat(actual)
        .ok()
        .asListOf(ProductOfferComposite.class)
        .usingRecursiveComparison()
        .isEqualTo(List.of(expectedProductOffer));
  }

  /**
   * Tests the creation of a new product offer.
   *
   * @see ProductOfferController#addProductOffer(CreateProductOfferComposite)
   */
  @Test
  @Sql(scripts = "save-product-offer.sql")
  void shouldSaveProductOffer_whenCreate_givenProductOfferRequest() {
    // given
    CreateProductOfferComposite givenRequest =
        CreateProductOfferComposite.builder()
            .productId(new ProductOfferProductId(1))
            .storeId(new StoreId(1))
            .productOfferDescription(new ProductOfferDescription("Product offer description"))
            .unitId(new ProductUnitId(1))
            .isActive(new ProductOfferActive(true))
            .price(ProductOfferPrice.of("10.0"))
            .build();

    ProductOffer expectedProductOffer =
        ProductOffer.builder()
            .id(new ProductOfferId(1))
            .store(
                Store.builder()
                    .id(new StoreId(1))
                    .name(new StoreName("stall"))
                    .vendorId(new StoreVendorId(1))
                    .description(new StoreDescription("Stall description"))
                    .active(new StoreActive(true))
                    .type(StoreType.STATIC)
                    .addressId(new StoreAddressId(1))
                    .build())
            .description(new ProductOfferDescription("Product offer description"))
            .productId(new ProductOfferProductId(1))
            .price(ProductOfferPrice.of("10.00"))
            .active(ProductOfferActive.TRUE)
            .productUnit(
                ProductUnit.builder()
                    .id(new ProductUnitId(1))
                    .name(new ProductUnitName("kg"))
                    .description(new ProductUnitDescription("Kilograms"))
                    .build())
            .readOnly(ProductOfferReadOnly.FALSE)
            .productName(new ProductOfferProductName("apple"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .build();

    // when
    Response actual = api().body(givenRequest).post("/product-offers");

    // then
    ProductOfferId productOfferId =
        ResponseAssert.assertThat(actual).ok().get(ProductOfferId.class);

    ProductOffer actualProductOffer = productOfferRepository.findById(productOfferId);
    assertThat(actualProductOffer)
        .usingRecursiveComparison()
        .ignoringFields(
            "id",
            "auditMetaData",
            "version",
            "productUnit.version",
            "productUnit.auditMetaData",
            "store.version",
            "store.auditMetaData",
            "store.deliveryOptions")
        .isEqualTo(expectedProductOffer);
  }

  @Test
  @Sql(scripts = "read-active-product-offers-by-store.sql")
  void shouldReturnActiveProductOffersByStore_whenGetProductOffersByStore_givenStoreId() {
    // given

    StoreId givenStoreId = new StoreId(1);
    ProductOfferComposite expectedProductOffer =
        ProductOfferComposite.builder()
            .productOfferId(new ProductOfferId(1))
            .productId(new ProductOfferProductId(1))
            .productOfferDescription(new ProductOfferDescription("Product offer description"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .productName(new ProductOfferProductName("apple"))
            .price(ProductOfferPrice.of("10.00"))
            .storeId(new StoreId(1))
            .storeName(new StoreName("stall"))
            .vendorId(new VendorId(1))
            .vendorName(new VendorName("vendor"))
            .unitId(new ProductUnitId(1))
            .unitName(new ProductUnitName("kg"))
            .unitDescription(new ProductUnitDescription("Kilograms"))
            .active(ProductOfferActive.TRUE)
            .version(new EntityVersion(1))
            .readOnly(ProductOfferReadOnly.FALSE)
            .build();

    List<ProductOfferComposite> expectedProductOffers = List.of(expectedProductOffer);

    // when
    Response actual = api().param("store_id", givenStoreId).get("/product-offers");

    // then
    assertThat(actual)
        .ok()
        .asListOf(ProductOfferComposite.class)
        .usingRecursiveComparison()
        .isEqualTo(expectedProductOffers);
  }

  /**
   * Tests the retrieval of product offer details by product offer ID.
   *
   * @see ProductOfferController#getProductOfferDetails(ProductOfferId)
   */
  @Test
  @Sql(scripts = "product-offer-details.sql")
  void shouldReturnProductOffer_whenGetProductOfferDetails_givenProductOfferId() {

    // given
    ProductOfferId givenProductOfferId = new ProductOfferId(1);

    ProductOfferComposite expectedProductOffer =
        ProductOfferComposite.builder()
            .productOfferId(new ProductOfferId(1))
            .productId(new ProductOfferProductId(1))
            .productOfferDescription(new ProductOfferDescription("Product offer description"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .productName(new ProductOfferProductName("apple"))
            .price(ProductOfferPrice.of("10.00"))
            .vendorId(new VendorId(1))
            .storeId(new StoreId(1))
            .storeName(new StoreName("stall"))
            .vendorName(new VendorName("vendor"))
            .unitId(new ProductUnitId(1))
            .unitName(new ProductUnitName("kg"))
            .unitDescription(new ProductUnitDescription("Kilograms"))
            .active(ProductOfferActive.TRUE)
            .version(new EntityVersion(1))
            .readOnly(ProductOfferReadOnly.FALSE)
            .build();

    // when
    Response actual = api().get("/product-offers/{id}", givenProductOfferId);

    // then
    ResponseAssert.assertThat(actual)
        .ok()
        .as(ProductOfferComposite.class)
        .usingRecursiveComparison()
        .isEqualTo(expectedProductOffer);
  }

  /**
   * Tests the update of an existing product offer.
   *
   * @see ProductOfferController#updateProductOffer(UpdateProductOfferComposite)
   */
  @Test
  @Sql(scripts = "product-offer-update.sql")
  void shouldUpdateProductOffer_whenUpdateProductOffer_givenUpdateProductOfferRequest() {

    // given

    ProductOfferId givenProductOfferId = new ProductOfferId(1);

    UpdateProductOfferComposite givenUpdateProductOfferComposite =
        UpdateProductOfferComposite.builder()
            .id(givenProductOfferId)
            .version(new EntityVersion(1))
            .imageKey(new ImageKey("8a47d0d4-0000-4ee8-af8e-0c0a62000000"))
            .price(ProductOfferPrice.of("11.11"))
            .productId(new ProductOfferProductId(2))
            .productOfferDescription(new ProductOfferDescription("new description"))
            .storeId(new StoreId(2))
            .unitId(new ProductUnitId(2))
            .build();

    ProductOffer expectedProductOffer =
        ProductOffer.builder()
            .id(new ProductOfferId(1))
            .store(
                Store.builder()
                    .id(new StoreId(1))
                    .name(new StoreName("stall"))
                    .vendorId(new StoreVendorId(1))
                    .description(new StoreDescription("Stall description"))
                    .active(new StoreActive(true))
                    .type(StoreType.STATIC)
                    .addressId(new StoreAddressId(1))
                    .build())
            .description(new ProductOfferDescription("new description"))
            .productId(new ProductOfferProductId(2))
            .price(ProductOfferPrice.of("11.11"))
            .active(ProductOfferActive.FALSE)
            .readOnly(ProductOfferReadOnly.FALSE)
            .productUnit(
                ProductUnit.builder()
                    .id(new ProductUnitId(2))
                    .name(new ProductUnitName("pc"))
                    .description(new ProductUnitDescription("Pieces"))
                    .build())
            .imageKey(new ImageKey("8a47d0d4-0000-4ee8-af8e-0c0a62000000"))
            .productName(new ProductOfferProductName("apple"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .build();

    // when
    Response actual = api().body(givenUpdateProductOfferComposite).post("/product-offers/update");

    // then
    actual.then().statusCode(OK.value());

    ProductOffer actualProductOffer = productOfferRepository.findById(givenProductOfferId);

    assertThat(actualProductOffer)
        .usingRecursiveComparison()
        .ignoringFields(
            "id",
            "auditMetaData",
            "version",
            "productUnit.version",
            "productUnit.auditMetaData",
            "store.version",
            "store.auditMetaData",
            "store.deliveryOptions")
        .isEqualTo(expectedProductOffer);
  }

  /**
   * Tests the activation of a product offer.
   *
   * @see ProductOfferController#activateProductOffer(ProductOfferIdWithVersionRequest)
   */
  @Test
  @Sql(scripts = "product-offer-update.sql")
  void shouldActivateProductOffer_whenActivateProductOffer_givenProductOfferIdWithVersionRequest() {

    // given

    ProductOfferIdWithVersionRequest givenProductOfferIdWithVersionRequest =
        ProductOfferIdWithVersionRequest.builder()
            .id(new ProductOfferId(1))
            .version(new EntityVersion(1))
            .build();

    ProductOfferId givenProductOfferId = new ProductOfferId(1);

    ProductOffer expectedProductOffer =
        ProductOffer.builder()
            .active(ProductOfferActive.TRUE)
            .readOnly(ProductOfferReadOnly.TRUE)
            .build();

    // when
    Response actual =
        api().body(givenProductOfferIdWithVersionRequest).post("/product-offers/activate");

    // then
    actual.then().statusCode(OK.value());

    ProductOffer actualProductOffer = productOfferRepository.findById(givenProductOfferId);

    assertThat(actualProductOffer)
        .usingRecursiveComparison()
        .comparingOnlyFields("active", "readOnly")
        .isEqualTo(expectedProductOffer);
  }

  /**
   * Tests the deactivation of a product offer.
   *
   * @see ProductOfferController#activateProductOffer(ProductOfferIdWithVersionRequest)
   */
  @Test
  @Sql(scripts = "product-offer-update.sql")
  void
      shouldDeactivateProductOffer_whenDeactivateProductOffer_givenProductOfferIdWithVersionRequest() {

    // given

    ProductOfferIdWithVersionRequest givenActivateProductOfferComposite =
        ProductOfferIdWithVersionRequest.builder()
            .id(new ProductOfferId(1))
            .version(new EntityVersion(1))
            .build();

    ProductOfferId givenProductOfferId = new ProductOfferId(1);

    ProductOffer expectedProductOffer =
        ProductOffer.builder().active(ProductOfferActive.FALSE).build();

    // when
    Response actual =
        api().body(givenActivateProductOfferComposite).post("/product-offers/deactivate");

    // then
    actual.then().statusCode(OK.value());

    ProductOffer actualProductOffer = productOfferRepository.findById(givenProductOfferId);

    assertThat(actualProductOffer)
        .usingRecursiveComparison()
        .comparingOnlyFields("active")
        .isEqualTo(expectedProductOffer);
  }

  /**
   * Tests the setting of a product offer as read-only.
   *
   * @see ProductOfferController#setReadOnly(SetProductOffersReadOnlyRequest)
   */
  @Test
  @Sql(scripts = "product-offer-update.sql")
  void
      shouldSetProductOfferAsReadOnly_whenSetReadonlyProductOffer_givenProductOfferIdWithVersionRequest() {

    // given

    SetProductOffersReadOnlyRequest givenSetProductOffersReadOnlyRequest =
        SetProductOffersReadOnlyRequest.builder()
            .productOfferIds(List.of(new ProductOfferId(1)))
            .build();

    ProductOfferId givenProductOfferId = new ProductOfferId(1);

    ProductOffer expectedProductOffer =
        ProductOffer.builder().readOnly(ProductOfferReadOnly.TRUE).build();

    // when
    Response actual =
        api().body(givenSetProductOffersReadOnlyRequest).post("/product-offers/set-read-only");

    // then
    actual.then().statusCode(OK.value());

    ProductOffer actualProductOffer = productOfferRepository.findById(givenProductOfferId);

    assertThat(actualProductOffer)
        .usingRecursiveComparison()
        .comparingOnlyFields("readOnly")
        .isEqualTo(expectedProductOffer);
  }
}
