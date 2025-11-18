package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Positive;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record OrderItemQuantity(
    @Positive @JsonValue @Column(name = "quantity") @Digits(integer = 2, fraction = 1)
        BigDecimal value)
    implements DomainAttribute {

  public static OrderItemQuantity of(String value) {
    return new OrderItemQuantity(new BigDecimal(value));
  }
}
