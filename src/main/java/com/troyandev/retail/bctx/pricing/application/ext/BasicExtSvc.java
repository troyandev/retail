package com.troyandev.retail.bctx.pricing.application.ext;

import java.util.List;
import java.util.Set;

import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreAddressId;
import com.troyandev.retail.core.buildingblock.application.ApplicationExternalService;

public interface BasicExtSvc extends ApplicationExternalService {

  public StoreAddressId addAddress(AddressCreationComposite addressCreationComposite);

  public List<AddressProjection> findAllById(Set<AddressId> addressIds);

  public AddressProjection findAdress(StoreAddressId addressId);
}
