package com.troyandev.retail.bctx.pricing.adapter.delivery_option;

import static com.troyandev.retail.test.api.assertions.ResponseAssert.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.test.context.jdbc.Sql;

import io.restassured.response.Response;

import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.DeliveryOptionProjection;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionDescription;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionName;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionPrice;
import com.troyandev.retail.test.api.AbstractApiTest;

class DeliveryOptionControllerApiTest extends AbstractApiTest {
  
  @Test
  @Sql("delivery-option-find-by-id.sql")
  void shouldReturnDeliveryOption_whenFindById_givenExistentDeliveryOptionId() {
    // given
    DeliveryOptionProjection expectedDeliveryOption =
        new DeliveryOptionProjection(
            new DeliveryOptionId(1),
            new DeliveryOptionName("delivery"),
            new DeliveryOptionDescription("Delivery description"),
            DeliveryOptionPrice.of("10.01"));

    DeliveryOptionId givenDeliveryOptionId = new DeliveryOptionId(1);
    // when
    
    Response actual = api().pathParam("id", givenDeliveryOptionId)
        .get("/pricing/delivery-options/{id}");
    
    // then
    assertThat(actual).ok().as(DeliveryOptionProjection.class).usingRecursiveComparison()
        .isEqualTo(expectedDeliveryOption);
  }

}
