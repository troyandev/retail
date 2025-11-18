package com.troyandev.retail.bctx.pricing.adapter.delivery_option;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowableOfType;
import static org.springframework.http.HttpStatus.OK;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import io.restassured.response.Response;

import com.troyandev.retail.bctx.pricing.application.composite.DeleteDeliveryOptionRequest;
import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.CreateDeliveryOptionComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.UpdateDeliveryOptionComposite;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.DeliveryOption;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.DeliveryOptionRepository;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionDescription;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionName;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionPrice;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.test.api.AbstractApiTest;
import com.troyandev.retail.test.api.assertions.ResponseAssert;

class AdminDeliveryOptionControllerApiTest extends AbstractApiTest {

  @Autowired private DeliveryOptionRepository deliveryOptionRepository;

  @Test
  @Sql("/com/troyandev/retail/test/add-admin-role.sql")
  void shouldCreateDeliveryOption_whenCreate_givenValidRequest() {
    // given
    CreateDeliveryOptionComposite request =
        CreateDeliveryOptionComposite.builder()
            .name(new DeliveryOptionName("Express Delivery"))
            .price(DeliveryOptionPrice.of("100.00")) // Use BigDecimal
            .description(new DeliveryOptionDescription("Fast delivery within 1 day"))
            .build();

    DeliveryOption expectedDeliveryOption =
        DeliveryOption.builder()
            .name(new DeliveryOptionName("Express Delivery"))
            .price(DeliveryOptionPrice.of("100.00"))
            .description(new DeliveryOptionDescription("Fast delivery within 1 day"))
            .build();

    // when
    Response response = api().body(request).post("/pricing/admin/delivery-options");

    // then
    DeliveryOptionId id = ResponseAssert.assertThat(response).ok().get(DeliveryOptionId.class);
    DeliveryOption actualDeliveryOption = deliveryOptionRepository.findById(id);

    assertThat(actualDeliveryOption)
        .usingRecursiveComparison()
        .ignoringFields("id", "auditMetaData", "version")
        .isEqualTo(expectedDeliveryOption);
  }

  @Test
  @Sql("/com/troyandev/retail/test/add-admin-role.sql")
  @Sql("update-delivery-option.sql")
  void shouldUpdateDeliveryOption_whenUpdate_givenValidRequest() {
    // given
    UpdateDeliveryOptionComposite request =
        UpdateDeliveryOptionComposite.builder()
            .id(new DeliveryOptionId(123))
            .name(new DeliveryOptionName("Standard Delivery"))
            .price(DeliveryOptionPrice.of("50.00")) // Use BigDecimal
            .description(new DeliveryOptionDescription("Standard delivery within 3-5 days"))
            .version(new EntityVersion(1))
            .build();

    DeliveryOption expectedDeliveryOption =
        DeliveryOption.builder()
            .id(new DeliveryOptionId(123))
            .name(new DeliveryOptionName("Standard Delivery"))
            .price(DeliveryOptionPrice.of("50.00"))
            .description(new DeliveryOptionDescription("Standard delivery within 3-5 days"))
            .build();

    // when
    Response response = api().body(request).post("/pricing/admin/delivery-options/update");

    // then
    response.then().statusCode(OK.value());
    DeliveryOption actualDeliveryOption = deliveryOptionRepository.findById(request.id());

    assertThat(actualDeliveryOption)
        .usingRecursiveComparison()
        .ignoringFields("auditMetaData", "version") // Ignore fields that can change automatically
        .isEqualTo(expectedDeliveryOption);
  }

  @Test
  @Sql("/com/troyandev/retail/test/add-admin-role.sql")
  @Sql("delete-delivery-option.sql")
  void shouldDeleteDeliveryOption_whenDelete_givenValidRequest() {
    // given
    DeliveryOptionId givenId = new DeliveryOptionId(123);

    DeleteDeliveryOptionRequest request =
        DeleteDeliveryOptionRequest.builder().id(givenId).version(new EntityVersion(1)).build();

    // when
    Response response = api().body(request).post("/pricing/admin/delivery-options/delete");

    // then
    ResponseAssert.assertThat(response).ok();
    NullPointerException actual =
        catchThrowableOfType(
            NullPointerException.class, () -> deliveryOptionRepository.findById(givenId));
    assertThat(actual).isNotNull();
  }
}
