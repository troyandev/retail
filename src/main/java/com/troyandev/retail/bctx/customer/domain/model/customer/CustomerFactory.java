package com.troyandev.retail.bctx.customer.domain.model.customer;

import org.springframework.stereotype.Component;

import com.troyandev.retail.bctx.customer.domain.composite.CustomerCreationComposite;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;

@Component
public class CustomerFactory implements DomainFactory {

  CustomerFactory() {}

  public Customer create(CustomerCreationComposite c) {

    return new Customer(c.name(), c.phoneNumber(), c.email(), c.addressId());
  }
}
