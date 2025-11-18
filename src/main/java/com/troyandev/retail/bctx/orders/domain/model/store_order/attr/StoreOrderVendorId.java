package com.troyandev.retail.bctx.orders.domain.model.store_order.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record StoreOrderVendorId(@JsonValue @Column(name = "vendor-vendor_id") Integer value)
    implements DomainAttribute {

  public static StoreOrderVendorId fromStoreVendorId(StoreVendorId storeVendorId) {
    return new StoreOrderVendorId(storeVendorId.value());
  }

  public static StoreOrderVendorId from(VendorId vendorId) {
    return new StoreOrderVendorId(vendorId.value());
  }
}
