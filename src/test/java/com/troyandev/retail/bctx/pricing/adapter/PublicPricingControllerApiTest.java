package com.troyandev.retail.bctx.pricing.adapter;

import static com.troyandev.retail.test.api.assertions.ResponseAssert.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.test.context.jdbc.Sql;

import io.restassured.response.Response;

import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreDeliveryOptionProjection;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionDescription;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionName;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionPrice;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.test.api.AbstractApiTest;

class PublicPricingControllerApiTest extends AbstractApiTest {

  /**
   * This test verifies that the delivery options for a given store ID are returned correctly.
   *
   * @see PublicPricingController#getDeliveryOptions(StoreId)
   */
  @Test
  @Sql("delivery-option-find-by-store-id.sql")
  void shouldReturnDeliveryOptions_whenGetDeliveryOptions_givenStoreId() {
    // given
    StoreId givenStoreId = new StoreId(1);

    List<StoreDeliveryOptionProjection> expectedDeliveryOption =
        List.of(
            StoreDeliveryOptionProjection.builder()
                .id(new DeliveryOptionId(1))
                .name(new DeliveryOptionName("delivery"))
                .price(DeliveryOptionPrice.of("10.01"))
                .description(new DeliveryOptionDescription("Delivery description"))
                .storeId(new StoreId(1))
                .build());

    // when
    Response actual =
        api().pathParam("storeId", givenStoreId).get("/pricing/public/delivery-options/{storeId}");

    // then
    assertThat(actual)
        .ok()
        .asListOf(StoreDeliveryOptionProjection.class)
        .usingRecursiveComparison()
        .isEqualTo(expectedDeliveryOption);
  }
}
