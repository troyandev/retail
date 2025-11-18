package com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record StoreOrderDeliveryAddressId(
    @JsonValue @Column(name = "basic-delivery_address_id") Integer value)
    implements DomainAttribute {

  public static StoreOrderDeliveryAddressId from(AddressId addressId) {
    return new StoreOrderDeliveryAddressId(addressId.value());
  }

  public AddressId toAddressId() {
    return new AddressId(value);
  }
}
