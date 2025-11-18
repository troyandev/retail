package com.troyandev.retail.bctx.customer.adapter.ext;

import java.security.Principal;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.basic.adapter.address.AddressController;
import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.customer.application.ext.BasicExtAppSvc;
import com.troyandev.retail.bctx.customer.application.ext.UserExtSvc;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerAddressId;
import com.troyandev.retail.core.adapter.auth.AuthenticationController;
import com.troyandev.retail.core.application.user.UserUpdateRequest;
import com.troyandev.retail.core.domain.composite.UserInfoProjection;
import com.troyandev.retail.core.domain.model.security.user.User;

@Service
public class CustomerExtSvcImpl implements BasicExtAppSvc, UserExtSvc {

  private final AddressController addressController;
  private final AuthenticationController authenticationController;

  CustomerExtSvcImpl(
      AddressController addressController, AuthenticationController authenticationController) {
    this.addressController = addressController;
    this.authenticationController = authenticationController;
  }

  @Override
  public boolean exists(CustomerAddressId addressId) {
    return addressController.exists(addressId.toAddressId());
  }

  @Override
  public AddressProjection getAddress(CustomerAddressId addressId) {
    return addressController.getAddress(addressId.toAddressId());
  }

  @Override
  public AddressId addAddress(AddressCreationComposite addressCreationComposite) {
    return addressController.addAddress(addressCreationComposite);
  }

  @Override
  public UserInfoProjection getCurrentUserDetails() {

    Principal principal = getPrincipal();

    return authenticationController.getUserDetails(principal);
  }

  private Principal getPrincipal() {
    User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    return currentUser::getUsername;
  }

  @Override
  public void updateUserDetails(UserUpdateRequest request) {
    Principal principal = getPrincipal();
    authenticationController.updateUser(request, principal);
  }
}
