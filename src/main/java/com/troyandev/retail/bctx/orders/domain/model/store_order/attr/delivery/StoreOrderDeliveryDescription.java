package com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionDescription;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record StoreOrderDeliveryDescription(
    @JsonValue @Column(name = "pricing-delivery_description") String value)
    implements DomainAttribute {

  public static StoreOrderDeliveryDescription from(DeliveryOptionDescription description) {
    return new StoreOrderDeliveryDescription(description.value());
  }
}
