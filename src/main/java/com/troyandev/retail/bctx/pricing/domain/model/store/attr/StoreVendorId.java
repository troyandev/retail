package com.troyandev.retail.bctx.pricing.domain.model.store.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record StoreVendorId(@Column(name = "vendor-vendor_id") @JsonValue Integer value)
    implements DomainAttribute {

  public VendorId toVendorId() {
    return new VendorId(value);
  }

  public boolean equals(VendorId vendorId) {
    return vendorId.equals(toVendorId());
  }

  public static StoreVendorId fromVendorId(VendorId vendorId) {
    return new StoreVendorId(vendorId.value());
  }
}
