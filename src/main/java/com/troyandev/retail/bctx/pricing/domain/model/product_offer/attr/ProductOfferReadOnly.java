package com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record ProductOfferReadOnly(
    @JsonValue @Column(name = "read_only", nullable = true) Boolean value)
    implements DomainAttribute {

  public static final ProductOfferReadOnly TRUE = new ProductOfferReadOnly(true);
  public static final ProductOfferReadOnly FALSE = new ProductOfferReadOnly(false);
}
