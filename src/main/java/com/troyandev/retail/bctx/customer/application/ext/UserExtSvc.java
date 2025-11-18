package com.troyandev.retail.bctx.customer.application.ext;

import com.troyandev.retail.core.application.user.UserUpdateRequest;
import com.troyandev.retail.core.buildingblock.application.ApplicationExternalService;
import com.troyandev.retail.core.domain.composite.UserInfoProjection;

public interface UserExtSvc extends ApplicationExternalService {

  public UserInfoProjection getCurrentUserDetails();

  public void updateUserDetails(UserUpdateRequest request);
}
