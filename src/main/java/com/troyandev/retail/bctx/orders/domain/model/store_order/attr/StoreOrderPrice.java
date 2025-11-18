package com.troyandev.retail.bctx.orders.domain.model.store_order.attr;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Digits;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record StoreOrderPrice(
    @JsonValue @Column(name = "price") @Digits(integer = 6, fraction = 2) BigDecimal value)
    implements DomainAttribute {

  public static StoreOrderPrice of(String value) {
    return new StoreOrderPrice(new BigDecimal(value));
  }
}
