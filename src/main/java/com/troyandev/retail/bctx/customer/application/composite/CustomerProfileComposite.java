package com.troyandev.retail.bctx.customer.application.composite;

import jakarta.annotation.Nullable;

import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;
import com.troyandev.retail.core.domain.model.security.user.UserFullName;

public record CustomerProfileComposite(
    UserEmail userEmail,
    UserFullName userFullName,
    EntityVersion userVersion,
    @Nullable CustomerWithAddressComposite customer)
    implements CompositeApplicationObject {

  public CustomerProfileComposite(
      UserEmail userEmail, UserFullName userFullName, EntityVersion userVersion) {
    this(userEmail, userFullName, userVersion, null);
  }
}
