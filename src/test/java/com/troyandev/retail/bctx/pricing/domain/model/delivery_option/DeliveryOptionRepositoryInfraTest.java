package com.troyandev.retail.bctx.pricing.domain.model.delivery_option;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.DeliveryOptionProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreDeliveryOptionProjection;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionDescription;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionName;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionPrice;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.test.infra.AbstractInfraTest;

class DeliveryOptionRepositoryInfraTest extends AbstractInfraTest {

  @Autowired private DeliveryOptionRepository deliveryOptionRepository;

  @Test
  @Sql("delivery-option-find-by-id.sql")
  void shouldReturnDeliveryOption_whenFindById_givenExistentDeliveryOptionId() {

    // given
    DeliveryOption expectedDeliveryOption =
        DeliveryOption.builder()
            .id(new DeliveryOptionId(1))
            .name(new DeliveryOptionName("delivery"))
            .price(DeliveryOptionPrice.of("10.01"))
            .description(new DeliveryOptionDescription("Delivery description"))
            .build();

    DeliveryOptionId givenDeliveryOptionId = new DeliveryOptionId(1);

    // when
    DeliveryOption actual = deliveryOptionRepository.findById(givenDeliveryOptionId);
    // then
    assertThat(actual)
        .usingRecursiveComparison()
        .ignoringFields("version", "auditMetaData")
        .isEqualTo(expectedDeliveryOption);
  }

  @Test
  @Sql("delivery-option-find-by-store-id.sql")
  void shouldReturnDeliveryOption_whenFindByStoreId_givenExistentDeliveryOptionId() {

    // given
    List<StoreDeliveryOptionProjection> expectedDeliveryOption =
        List.of(
            StoreDeliveryOptionProjection.builder()
                .id(new DeliveryOptionId(1))
                .name(new DeliveryOptionName("delivery"))
                .price(DeliveryOptionPrice.of("10.01"))
                .description(new DeliveryOptionDescription("Delivery description"))
                .storeId(new StoreId(1))
                .build());

    StoreId givenStoreId = new StoreId(1);

    // when
    List<StoreDeliveryOptionProjection> actual = deliveryOptionRepository.list(givenStoreId);
    // then
    assertThat(actual)
        .usingRecursiveComparison()
        .ignoringFields("version", "auditMetaData")
        .isEqualTo(expectedDeliveryOption);
  }

  @Test
  @Sql("delivery-option-find-by-id.sql")
  void shouldReturnDeliveryOptionProjection_whenFindById_givenExistentDeliveryOptionId() {

    // given
    DeliveryOptionProjection expectedDeliveryOption =
        new DeliveryOptionProjection(
            new DeliveryOptionId(1),
            new DeliveryOptionName("delivery"),
            new DeliveryOptionDescription("Delivery description"),
            DeliveryOptionPrice.of("10.01"));

    DeliveryOptionId givenDeliveryOptionId = new DeliveryOptionId(1);

    // when
    DeliveryOptionProjection actual =
        deliveryOptionRepository.getDeliveryOption(givenDeliveryOptionId);
    // then
    assertThat(actual).usingRecursiveComparison().isEqualTo(expectedDeliveryOption);
  }
}
