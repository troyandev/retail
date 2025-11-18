package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductName;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record OrderItemProductName(@JsonValue @Column(name = "product-product_name") String value)
    implements DomainAttribute {

  public static OrderItemProductName of(ProductOfferProductName productName) {
    return new OrderItemProductName(productName.value());
  }
}
