package com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductDescription;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record ProductOfferProductDescription(
    @JsonValue @Column(name = "product-product_description") @NotBlank String value)
    implements DomainAttribute {

  public static ProductOfferProductDescription from(ProductDescription productDescription) {
    return new ProductOfferProductDescription(productDescription.value());
  }
}
