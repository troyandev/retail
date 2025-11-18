package com.troyandev.retail.bctx.basic.application.address;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.Address;
import com.troyandev.retail.bctx.basic.domain.model.address.AddressFactory;
import com.troyandev.retail.bctx.basic.domain.model.address.AddressRepository;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.core.buildingblock.application.ApplicationService;

@Service
public class AddressAppSvc implements ApplicationService {

  private final AddressRepository addressRepository;
  private final AddressFactory addressFactory;

  AddressAppSvc(AddressRepository addressRepository, AddressFactory addressFactory) {
    this.addressRepository = addressRepository;
    this.addressFactory = addressFactory;
  }

  public AddressId createAddress(AddressCreationComposite addressCreationComposite) {

    Address address = addressFactory.create(addressCreationComposite);

    addressRepository.save(address);

    return address.getId();
  }

  public List<AddressProjection> list(Set<AddressId> addressIds) {
    return addressRepository.findAllById(addressIds);
  }

  public AddressProjection find(AddressId addressId) {
    return addressRepository.find(addressId);
  }

  public boolean exists(AddressId addressId) {
    return addressRepository.exists(addressId);
  }
}
