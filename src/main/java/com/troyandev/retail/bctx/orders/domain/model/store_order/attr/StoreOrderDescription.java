package com.troyandev.retail.bctx.orders.domain.model.store_order.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDescription;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record StoreOrderDescription(@JsonValue @Column(name = "description") String value)
    implements DomainAttribute {


  public static StoreOrderDescription from(OrderDescription description) {
    return new StoreOrderDescription(description.value());
  }
}
