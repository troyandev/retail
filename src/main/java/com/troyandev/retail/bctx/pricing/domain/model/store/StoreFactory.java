package com.troyandev.retail.bctx.pricing.domain.model.store;

import org.springframework.stereotype.Component;

import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreCreationComposite;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreAddressId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;

@Component
public class StoreFactory implements DomainFactory {

  StoreFactory() {}

  public Store createStore(
      StoreCreationComposite creationComposite, StoreAddressId addressId, StoreVendorId vendorId) {
    return new Store(
        creationComposite.name(),
        creationComposite.description(),
        creationComposite.isActive(),
        vendorId,
        addressId,
        creationComposite.imageKey(),
        creationComposite.phoneNumber(),
        creationComposite.type());
  }
}
