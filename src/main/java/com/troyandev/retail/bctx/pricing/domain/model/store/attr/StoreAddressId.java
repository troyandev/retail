package com.troyandev.retail.bctx.pricing.domain.model.store.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record StoreAddressId(@Column(name = "basic-address_id") @JsonValue Integer value)
    implements DomainAttribute {


  public static StoreAddressId fromAddresId(AddressId addressId) {
    return new StoreAddressId(addressId.value());
  }

  public AddressId toAddressId() {
    return new AddressId(value);
  }

  public boolean equals(AddressId addressId) {
    return addressId.equals(toAddressId());
  }
}
