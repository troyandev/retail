package com.troyandev.retail.bctx.pricing.adapter;

import static com.troyandev.retail.test.api.assertions.ResponseAssert.assertThat;

import java.util.Set;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import io.restassured.response.Response;

import com.troyandev.retail.bctx.pricing.application.store.AttachDeliveryOptionToStoreRequest;
import com.troyandev.retail.bctx.pricing.application.store.DetachDeliveryOptionFromStoreRequest;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.DeliveryOption;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionDescription;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionName;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionPrice;
import com.troyandev.retail.bctx.pricing.domain.model.store.Store;
import com.troyandev.retail.bctx.pricing.domain.model.store.StoreRepository;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.test.api.AbstractApiTest;

class AdminPricingControllerApiTest extends AbstractApiTest {

  @Autowired private StoreRepository storeRepository;

  @Sql("/com/troyandev/retail/test/add-admin-role.sql")
  @Sql("attach-delivery-option-to-store.sql")
  @Test
  void shouldAttachDeliveryOption_whenAttachDeliveryOption_givenStoreIdAndDeliveryOptionId() {

    // given
    StoreId storeId = new StoreId(1); // Example StoreId
    AttachDeliveryOptionToStoreRequest givenRequest =
        AttachDeliveryOptionToStoreRequest.builder()
            .deliveryOptionId(new DeliveryOptionId(2))
            .storeVersion(new EntityVersion(1))
            .build();

    Set<DeliveryOption> expectedDeliveryOptions =
        Set.of(
            DeliveryOption.builder()
                .id(new DeliveryOptionId(1))
                .name(new DeliveryOptionName("Standard Shipping"))
                .description(new DeliveryOptionDescription("Standard delivery option"))
                .price(DeliveryOptionPrice.of("100.00"))
                .build(),
            DeliveryOption.builder()
                .id(new DeliveryOptionId(2))
                .name(new DeliveryOptionName("Urgent Shipping"))
                .description(new DeliveryOptionDescription("Urgent delivery option"))
                .price(DeliveryOptionPrice.of("100.00"))
                .build());

    // when
    Response actual =
        api()
            .body(givenRequest)
            .post("/pricing/admin/stores/{storeId}/attach-delivery-option", storeId);

    // then
    assertThat(actual).ok();
    Store actualStore = storeRepository.findById(storeId);
    Set<DeliveryOption> actualDeliveryOptions = actualStore.getDeliveryOptions();
    Assertions.assertThat(actualDeliveryOptions)
        .usingRecursiveComparison()
        .ignoringFields("id", "version", "auditMetaData")
        .isEqualTo(expectedDeliveryOptions);
  }

  @Sql("/com/troyandev/retail/test/add-admin-role.sql")
  @Sql("detach-delivery-option-to-store.sql")
  @Test
  void shouldDetachDeliveryOption_whenDetachDeliveryOption_givenStoreIdAndDeliveryOptionId() {

    // given
    StoreId storeId = new StoreId(1); // Example StoreId
    DetachDeliveryOptionFromStoreRequest givenRequest =
        DetachDeliveryOptionFromStoreRequest.builder()
            .deliveryOptionId(new DeliveryOptionId(2))
            .storeVersion(new EntityVersion(1))
            .build();

    Set<DeliveryOption> expectedDeliveryOptions =
        Set.of(
            DeliveryOption.builder()
                .id(new DeliveryOptionId(1))
                .name(new DeliveryOptionName("Standard Shipping"))
                .description(new DeliveryOptionDescription("Standard delivery option"))
                .price(DeliveryOptionPrice.of("100.00"))
                .build());

    // when
    Response actual =
        api()
            .body(givenRequest)
            .post("/pricing/admin/stores/{storeId}/detach-delivery-option", storeId);

    // then
    assertThat(actual).ok();
    Store actualStore = storeRepository.findById(storeId);
    Set<DeliveryOption> actualDeliveryOptions = actualStore.getDeliveryOptions();
    Assertions.assertThat(actualDeliveryOptions)
        .usingRecursiveComparison()
        .ignoringFields("id", "version", "auditMetaData")
        .isEqualTo(expectedDeliveryOptions);
  }
}
