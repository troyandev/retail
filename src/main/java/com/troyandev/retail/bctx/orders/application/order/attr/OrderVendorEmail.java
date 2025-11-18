package com.troyandev.retail.bctx.orders.application.order.attr;

import jakarta.validation.constraints.Email;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.pricing.application.store.attr.StoreVendorEmail;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.core.buildingblock.application.ApplicationAttribute;

public record OrderVendorEmail(@Email @JsonValue String value) implements ApplicationAttribute {

  public VendorEmail toVendorEmail() {
    return new VendorEmail(value);
  }

  public StoreVendorEmail toStoreVendorEmal() {
    return new StoreVendorEmail(value);
  }
}
