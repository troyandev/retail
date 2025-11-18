package com.troyandev.retail.bctx.orders.domain.model.order.attr;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Digits;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record OrderPrice(
    @JsonValue @Column(name = "price") @Digits(integer = 6, fraction = 2) BigDecimal value)
    implements DomainAttribute {

  public static OrderPrice of(String value) {
    return new OrderPrice(new BigDecimal(value));
  }
}
