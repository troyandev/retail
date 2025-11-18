package com.troyandev.retail.core.domain.model.security.role;

import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

/** Role name should always start with ROLE_ because of spring security convention. */
public enum RoleName implements DomainAttribute {
  ROLE_ADMIN,
  ROLE_CUSTOMER,
  ROLE_VENDOR;
}
