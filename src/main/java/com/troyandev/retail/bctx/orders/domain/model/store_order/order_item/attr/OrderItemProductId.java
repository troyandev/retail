package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record OrderItemProductId(@Column(name = "product-product_id") @JsonValue Integer value)
    implements DomainAttribute {

  public static OrderItemProductId of(ProductOfferProductId productId) {
    return new OrderItemProductId(productId.value());
  }
}
