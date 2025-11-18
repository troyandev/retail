package com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.PositiveOrZero;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionPrice;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record StoreOrderDeliveryPrice(
    @PositiveOrZero
        @JsonValue
        @Column(name = "pricing-delivery_price")
        @Digits(integer = 4, fraction = 2)
        BigDecimal value)
    implements DomainAttribute {

  public static StoreOrderDeliveryPrice from(DeliveryOptionPrice price) {
    return new StoreOrderDeliveryPrice(price.value());
  }

  public static StoreOrderDeliveryPrice of(String value) {
    return new StoreOrderDeliveryPrice(new BigDecimal(value));
  }
}
