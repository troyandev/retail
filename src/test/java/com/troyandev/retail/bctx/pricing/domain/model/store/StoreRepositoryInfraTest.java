package com.troyandev.retail.bctx.pricing.domain.model.store;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.DeliveryOption;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionDescription;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionName;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionPrice;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreActive;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreAddressId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreDescription;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StorePhoneNumber;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreType;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.core.domain.model.image.ImageKey;
import com.troyandev.retail.test.infra.AbstractInfraTest;

class StoreRepositoryInfraTest extends AbstractInfraTest {

  @Autowired private StoreRepository storeRepository;

  @Test
  @Sql("update-store.sql")
  void shouldReturnStore_whenFindById_givenStoreId() {
    // given
    StoreId givenStoreId = new StoreId(1);

    DeliveryOption expectedDeliveryOption =
        DeliveryOption.builder()
            .id(new DeliveryOptionId(1))
            .name(new DeliveryOptionName("delivery"))
            .price(DeliveryOptionPrice.of("10.01"))
            .description(new DeliveryOptionDescription("Delivery description"))
            .build();

    Store expectedStore =
        Store.builder()
            .id(givenStoreId)
            .name(new StoreName("stall"))
            .description(new StoreDescription("Stall description"))
            .vendorId(new StoreVendorId(1))
            .active(new StoreActive(true))
            .addressId(new StoreAddressId(1))
            .imageKey(new ImageKey("8a47d0d4-bd10-4ee8-af8e-0c0a62b88422"))
            .phoneNumber(new StorePhoneNumber(123456789))
            .type(StoreType.PRIVATE)
            .deliveryOptions(Set.of(expectedDeliveryOption))
            .build();

    // when
    Store actual = storeRepository.findById(givenStoreId);

    // then
    assertThat(actual)
        .usingRecursiveComparison()
        .ignoringFields(
            "version", "auditMetaData", "deliveryOptions.version", "deliveryOptions.auditMetaData")
        .isEqualTo(expectedStore);
  }
}
