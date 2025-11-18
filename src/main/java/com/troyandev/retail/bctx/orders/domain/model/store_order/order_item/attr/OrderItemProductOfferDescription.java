package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferDescription;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record OrderItemProductOfferDescription(
    @JsonValue @Column(name = "pricing-product_offer_description") String value)
    implements DomainAttribute {

  public static OrderItemProductOfferDescription of(ProductOfferDescription description) {
    return new OrderItemProductOfferDescription(description.value());
  }
}
