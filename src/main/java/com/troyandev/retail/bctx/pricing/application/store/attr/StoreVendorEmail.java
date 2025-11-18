package com.troyandev.retail.bctx.pricing.application.store.attr;

import jakarta.validation.constraints.Email;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.core.buildingblock.application.ApplicationAttribute;

public record StoreVendorEmail(@Email @JsonValue String value) implements ApplicationAttribute {

  public static StoreVendorEmail fromVendorEmail(VendorEmail email) {
    return new StoreVendorEmail(email.value());
  }

  public VendorEmail toVendorEmail() {
    return new VendorEmail(value);
  }
}
