package com.troyandev.retail.bctx.orders.domain.model.store_order.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record StoreOrderStoreId(@JsonValue @Column(name = "pricing-store_id") Integer value)
    implements DomainAttribute {


  public static StoreOrderStoreId from(StoreId k) {
    return new StoreOrderStoreId(k.value());
  }

  public StoreId toStoreId() {
    return new StoreId(value);
  }
}
