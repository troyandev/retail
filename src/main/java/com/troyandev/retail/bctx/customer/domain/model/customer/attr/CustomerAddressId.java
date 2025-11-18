package com.troyandev.retail.bctx.customer.domain.model.customer.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record CustomerAddressId(@Column(name = "basic-address_id") @JsonValue Integer value)
    implements DomainAttribute {

  public AddressId toAddressId() {
    return new AddressId(value);
  }

  public static CustomerAddressId fromAddressId(AddressId addressId) {
    return new CustomerAddressId(addressId.value());
  }

  public boolean equals(AddressId addressId) {
    return addressId.equals(toAddressId());
  }
}
