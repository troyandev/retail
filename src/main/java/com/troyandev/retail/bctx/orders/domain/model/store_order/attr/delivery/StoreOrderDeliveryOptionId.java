package com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record StoreOrderDeliveryOptionId(
    @JsonValue @Column(name = "pricing-delivery_option_id") Integer value)
    implements DomainAttribute {

  public static StoreOrderDeliveryOptionId from(DeliveryOptionId deliveryOptionId) {
    return new StoreOrderDeliveryOptionId(deliveryOptionId.value());
  }

  public DeliveryOptionId toDeliveryOptionId() {
    return new DeliveryOptionId(value);
  }
}
