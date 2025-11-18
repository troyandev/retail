package com.troyandev.retail.bctx.vendor.adapter.ext;

import java.security.Principal;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.vendor.application.ext.UserExtSvc;
import com.troyandev.retail.core.adapter.auth.AuthenticationController;
import com.troyandev.retail.core.domain.composite.UserInfoProjection;
import com.troyandev.retail.core.domain.model.security.user.User;

@Service
public class VendorExtService implements UserExtSvc {

  private final AuthenticationController authenticationController;

  VendorExtService(AuthenticationController authenticationController) {
    this.authenticationController = authenticationController;
  }

  @Override
  public UserInfoProjection getCurrentUserDetails() {

    User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    Principal principal = currentUser::getUsername;

    return authenticationController.getUserDetails(principal);
  }
}
