package com.troyandev.retail.bctx.vendor.application.ext;

import com.troyandev.retail.core.buildingblock.domain.DomainExternalService;
import com.troyandev.retail.core.domain.composite.UserInfoProjection;

public interface UserExtSvc extends DomainExternalService {

  public UserInfoProjection getCurrentUserDetails();
}
