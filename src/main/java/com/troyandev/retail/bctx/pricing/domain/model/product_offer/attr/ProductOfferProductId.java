package com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductId;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record ProductOfferProductId(@Column(name = "product-product_id") @JsonValue Integer value)
    implements DomainAttribute {

  public ProductOfferProductId(String value) {
    this(Integer.valueOf(value));
  }

  public ProductId toProductId() {
    return new ProductId(value);
  }

  public boolean equals(ProductId productId) {
    return productId.equals(toProductId());
  }
}
