package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductDescription;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record OrderItemProductDescription(
    @JsonValue @Column(name = "product-product_description") String value)
    implements DomainAttribute {

  public static OrderItemProductDescription of(ProductOfferProductDescription productDescription) {
    return new OrderItemProductDescription(productDescription.value());
  }
}
