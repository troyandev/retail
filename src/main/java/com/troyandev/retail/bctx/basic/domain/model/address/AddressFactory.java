package com.troyandev.retail.bctx.basic.domain.model.address;

import org.springframework.stereotype.Component;

import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;

@Component
public class AddressFactory implements DomainFactory {

  AddressFactory() {}

  public Address create(AddressCreationComposite addressCreationComposite) {
    return new Address(
        addressCreationComposite.country(),
        addressCreationComposite.city(),
        addressCreationComposite.postalCode(),
        addressCreationComposite.addressLine1(),
        addressCreationComposite.addressLine2(),
        addressCreationComposite.location());
  }
}
