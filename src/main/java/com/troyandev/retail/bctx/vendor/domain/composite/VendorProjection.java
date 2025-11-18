package com.troyandev.retail.bctx.vendor.domain.composite;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorName;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorPhoneNumber;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;

public record VendorProjection(
    VendorId id,
    VendorName name,
    VendorPhoneNumber phoneNumber,
    VendorEmail email,
    EntityVersion version)
    implements CompositeDomainObject {

  @QueryProjection
  public VendorProjection(
      VendorId id,
      VendorName name,
      VendorPhoneNumber phoneNumber,
      VendorEmail email,
      Integer version) {
    this(id, name, phoneNumber, email, new EntityVersion(version));
  }
}
