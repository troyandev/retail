package com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.PositiveOrZero;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record ProductOfferPrice(
    @PositiveOrZero @JsonValue @Column(name = "price") @Digits(integer = 4, fraction = 2)
        BigDecimal value)
    implements DomainAttribute {

  public static ProductOfferPrice of(String value) {
    return new ProductOfferPrice(new BigDecimal(value));
  }
}
