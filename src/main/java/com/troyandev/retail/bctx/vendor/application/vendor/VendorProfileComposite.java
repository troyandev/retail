package com.troyandev.retail.bctx.vendor.application.vendor;

import jakarta.annotation.Nullable;

import com.troyandev.retail.bctx.vendor.domain.composite.VendorProjection;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;
import com.troyandev.retail.core.domain.model.security.user.UserFullName;

public record VendorProfileComposite(
    UserFullName fullName,
    UserEmail userEmail,
    EntityVersion userVersion,
    @Nullable VendorProjection vendor)
    implements CompositeApplicationObject {

  public VendorProfileComposite(
      UserFullName fullName, UserEmail userEmail, EntityVersion userVersion) {
    this(fullName, userEmail, userVersion, null);
  }
}
