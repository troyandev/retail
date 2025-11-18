package com.troyandev.retail.bctx.pricing.domain.model.product_offer;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferProjection;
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
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;
import com.troyandev.retail.test.infra.AbstractInfraTest;

class ProductOfferRepositoryInfraTest extends AbstractInfraTest {

  @Autowired private ProductOfferRepository productOfferRepository;

  @Test
  @Sql("update-product-offer.sql")
  void shouldReturnProductOffer_whenFindById_givenExistentProductOfferId() {
    // given
    ProductOfferId givenProductOfferId = new ProductOfferId(1);
    ProductOffer expectedProductOffer =
        ProductOffer.builder()
            .id(givenProductOfferId)
            .store(
                Store.builder()
                    .id(new StoreId(1))
                    .name(new StoreName("stall"))
                    .vendorId(new StoreVendorId(1))
                    .description(new StoreDescription("Stall description"))
                    .active(new StoreActive(true))
                    .addressId(new StoreAddressId(1))
                    .imageKey(new ImageKey("8a47d0d4-bd10-4ee8-af8e-0c0a62b88422"))
                    .type(StoreType.STATIC)
                    .build())
            .description(new ProductOfferDescription("Product offer description"))
            .productId(new ProductOfferProductId(1))
            .price(ProductOfferPrice.of("10.00"))
            .active(ProductOfferActive.TRUE)
            .readOnly(ProductOfferReadOnly.TRUE)
            .imageKey(new ImageKey("8a47d0d4-bd10-4ee8-af8e-0c0a62b88422"))
            .productUnit(
                ProductUnit.builder()
                    .id(new ProductUnitId(1))
                    .name(new ProductUnitName("kg"))
                    .description(new ProductUnitDescription("Kilograms"))
                    .build())
            .productName(new ProductOfferProductName("apple"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .build();

    // when
    ProductOffer actual = productOfferRepository.findById(givenProductOfferId);

    // then
    assertThat(actual)
        .usingRecursiveComparison()
        .ignoringFields(
            "version",
            "auditMetaData",
            "productUnit.version",
            "productUnit.auditMetaData",
            "store.version",
            "store.auditMetaData",
            "store.deliveryOptions")
        .isEqualTo(expectedProductOffer);
  }

  @Sql("read-all-product-offers.sql")
  @Test
  void shouldReturnProductOffers_whenListAllActiveProductOffers_givenNothing() {
    // given
    ProductOfferProjection expectedProductOffer =
        ProductOfferProjection.builder()
            .productId(new ProductOfferProductId(1))
            .storeId(new StoreId(1))
            .storeName(new StoreName("stall"))
            .id(new ProductOfferId(1))
            .description(new ProductOfferDescription("Product offer description"))
            .price(ProductOfferPrice.of("10.00"))
            .vendorId(new StoreVendorId(1))
            .imageKey(new ImageKey("8a47d0d4-bd10-4ee8-af8e-0c0a62b88422"))
            .unitId(new ProductUnitId(1))
            .unitName(new ProductUnitName("kg"))
            .unitDescription(new ProductUnitDescription("Kilograms"))
            .active(ProductOfferActive.TRUE)
            .version(new EntityVersion(1))
            .readOnly(ProductOfferReadOnly.TRUE)
            .productName(new ProductOfferProductName("apple"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .build();
    List<ProductOfferProjection> expectedProductOffers = List.of(expectedProductOffer);

    // when
    List<ProductOfferProjection> actual = productOfferRepository.listAllActiveProductOffers(null);

    // then
    assertThat(actual).isEqualTo(expectedProductOffers);
  }

  @Sql("read-all-product-offers.sql")
  @Test
  void shouldReturnProductOffers_whenListAllProductOffers_givenNothing() {
    // given
    ProductOfferProjection expectedActiveProductOffer =
        ProductOfferProjection.builder()
            .productId(new ProductOfferProductId(1))
            .storeId(new StoreId(1))
            .storeName(new StoreName("stall"))
            .id(new ProductOfferId(1))
            .description(new ProductOfferDescription("Product offer description"))
            .price(ProductOfferPrice.of("10.00"))
            .vendorId(new StoreVendorId(1))
            .imageKey(new ImageKey("8a47d0d4-bd10-4ee8-af8e-0c0a62b88422"))
            .unitId(new ProductUnitId(1))
            .unitName(new ProductUnitName("kg"))
            .unitDescription(new ProductUnitDescription("Kilograms"))
            .active(ProductOfferActive.TRUE)
            .version(new EntityVersion(1))
            .readOnly(ProductOfferReadOnly.TRUE)
            .productName(new ProductOfferProductName("apple"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .build();

    ProductOfferProjection expectedNotActiveProductOffer =
        ProductOfferProjection.builder()
            .productId(new ProductOfferProductId(1))
            .storeId(new StoreId(1))
            .storeName(new StoreName("stall"))
            .id(new ProductOfferId(2))
            .description(new ProductOfferDescription("Product offer description not active"))
            .price(ProductOfferPrice.of("10.00"))
            .vendorId(new StoreVendorId(1))
            .imageKey(new ImageKey("8a47d0d4-bd10-4ee8-af8e-0c0a62b88422"))
            .unitId(new ProductUnitId(1))
            .unitName(new ProductUnitName("kg"))
            .unitDescription(new ProductUnitDescription("Kilograms"))
            .active(ProductOfferActive.FALSE)
            .version(new EntityVersion(1))
            .readOnly(ProductOfferReadOnly.FALSE)
            .productName(new ProductOfferProductName("apple"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .build();

    List<ProductOfferProjection> expectedProductOffers =
        List.of(expectedNotActiveProductOffer, expectedActiveProductOffer);

    // when
    List<ProductOfferProjection> actual =
        productOfferRepository.listAllActiveProductOffers(ProductOfferActive.FALSE);

    // then
    assertThat(actual).usingRecursiveComparison().isEqualTo(expectedProductOffers);
  }

  @Sql("read-active-product-offers-by-store.sql")
  @Test
  void shouldReturnProductOffers_whenListActiveProductOffers_givenStoreId() {
    // given
    StoreId givenStoreId = new StoreId(1);

    ProductOfferProjection expectedProductOffer =
        ProductOfferProjection.builder()
            .productId(new ProductOfferProductId(1))
            .storeId(new StoreId(1))
            .storeName(new StoreName("stall"))
            .id(new ProductOfferId(1))
            .imageKey(new ImageKey("8a47d0d4-bd10-4ee8-af8e-0c0a62b88422"))
            .description(new ProductOfferDescription("Product offer description"))
            .price(ProductOfferPrice.of("10.00"))
            .vendorId(new StoreVendorId(1))
            .unitId(new ProductUnitId(1))
            .unitName(new ProductUnitName("kg"))
            .unitDescription(new ProductUnitDescription("Kilograms"))
            .active(ProductOfferActive.TRUE)
            .version(new EntityVersion(1))
            .readOnly(ProductOfferReadOnly.FALSE)
            .productName(new ProductOfferProductName("apple"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .build();
    List<ProductOfferProjection> expectedProductOffers = List.of(expectedProductOffer);

    // when
    List<ProductOfferProjection> actual =
        productOfferRepository.listActiveProductOffersByStoreId(givenStoreId, null);

    // then
    assertThat(actual).isEqualTo(expectedProductOffers);
    // MUT not contains:
    // productOfferId = 3 because isActive != true
    // productOfferId = 3 because storeId != 1
  }

  @Sql("product-offer-details.sql")
  @Test
  void shouldReturnProductOffer_whenFindProductOfferDetailsById_givenProductOfferId() {
    // given
    ProductOfferId givenId = new ProductOfferId(1);

    ProductOfferProjection expectedProductOffer =
        ProductOfferProjection.builder()
            .productId(new ProductOfferProductId(1))
            .storeId(new StoreId(1))
            .storeName(new StoreName("stall"))
            .id(new ProductOfferId(1))
            .description(new ProductOfferDescription("Product offer description"))
            .price(ProductOfferPrice.of("10.00"))
            .vendorId(new StoreVendorId(1))
            .imageKey(new ImageKey("8a47d0d4-bd10-4ee8-af8e-0c0a62b88422"))
            .unitId(new ProductUnitId(1))
            .unitName(new ProductUnitName("kg"))
            .unitDescription(new ProductUnitDescription("Kilograms"))
            .active(ProductOfferActive.TRUE)
            .version(new EntityVersion(1))
            .readOnly(ProductOfferReadOnly.FALSE)
            .productName(new ProductOfferProductName("apple"))
            .productDescription(new ProductOfferProductDescription("red apples"))
            .build();

    // when
    ProductOfferProjection actual = productOfferRepository.findProductOfferDetailsById(givenId);

    // then
    assertThat(actual).isEqualTo(expectedProductOffer);
  }

  @Test
  @Sql("read-product-offer-ids-by-vendor.sql")
  void shouldReturnProductOffersIds_whenListProductOfferIdsByVendorId_givenVendorId() {
    // given
    StoreVendorId givenVendorId = new StoreVendorId(1);
    List<ProductOfferId> expectedProductOfferIds = List.of(new ProductOfferId(1));

    // when
    List<ProductOfferId> actual =
        productOfferRepository.listProductOfferIdsByVendorId(givenVendorId);

    // then
    assertThat(actual).isEqualTo(expectedProductOfferIds);
  }
}
