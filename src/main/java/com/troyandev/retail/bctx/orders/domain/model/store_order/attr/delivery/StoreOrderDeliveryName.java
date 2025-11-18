package com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionName;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record StoreOrderDeliveryName(
    @JsonValue @Column(name = "pricing-delivery_name") String value) implements DomainAttribute {


  public static StoreOrderDeliveryName from(DeliveryOptionName name) {
    return new StoreOrderDeliveryName(name.value());
  }
}
