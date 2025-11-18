package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitName;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record OrderItemProductUnitName(
    @JsonValue @Column(name = "product-product_unit_name") String value)
    implements DomainAttribute {


  public static OrderItemProductUnitName of(ProductUnitName unitName) {
    return new OrderItemProductUnitName(unitName.value());
  }
}
