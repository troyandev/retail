package com.troyandev.retail.bctx.customer.application.ext;

import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerAddressId;
import com.troyandev.retail.core.buildingblock.application.ApplicationExternalService;

public interface BasicExtAppSvc extends ApplicationExternalService {

  public boolean exists(CustomerAddressId addressId);

  public AddressProjection getAddress(CustomerAddressId addressId);

  AddressId addAddress(AddressCreationComposite addressCreationComposite);
}
