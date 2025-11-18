package com.troyandev.retail.bctx.vendor.domain.model.vendor;

import org.springframework.stereotype.Component;

import com.troyandev.retail.bctx.vendor.domain.composite.VendorCreationComposite;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;

@Component
public class VendorFactory implements DomainFactory {

  VendorFactory() {}

  public Vendor create(VendorCreationComposite vednorCreationComposite) {
    return new Vendor(
        vednorCreationComposite.name(),
        vednorCreationComposite.phoneNumber(),
        vednorCreationComposite.email());
  }
}
