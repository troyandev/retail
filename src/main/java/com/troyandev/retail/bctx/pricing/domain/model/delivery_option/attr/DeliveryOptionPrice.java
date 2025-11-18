package com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.PositiveOrZero;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record DeliveryOptionPrice(
    @PositiveOrZero @JsonValue @Column(name = "price") @Digits(integer = 4, fraction = 2)
        BigDecimal value)
    implements DomainAttribute {

  public static DeliveryOptionPrice of(String value) {
    return new DeliveryOptionPrice(new BigDecimal(value));
  }
}
