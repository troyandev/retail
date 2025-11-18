package com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record ProductOfferActive(@JsonValue @Column(name = "active") Boolean value)
    implements DomainAttribute {

  public static final ProductOfferActive TRUE = new ProductOfferActive(true);
  public static final ProductOfferActive FALSE = new ProductOfferActive(false);

  public ProductOfferActive(String value) {
    this(Boolean.valueOf(value));
  }
}
