package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitDescription;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record OrderItemProductUnitDescription(
    @JsonValue @Column(name = "product-product_unit_description") String value)
    implements DomainAttribute {

  public static OrderItemProductUnitDescription of(ProductUnitDescription unitDescription) {
    return new OrderItemProductUnitDescription(unitDescription.value());
  }
}
