package com.troyandev.retail.bctx.customer.domain.composite;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerAddressId;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerEmail;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerId;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerName;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerPhoneNumber;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;

public record CustomerProjection(
    CustomerId id,
    CustomerName name,
    CustomerPhoneNumber phoneNumber,
    CustomerEmail email,
    CustomerAddressId addressId,
    EntityVersion version)
    implements CompositeDomainObject {

  @QueryProjection
  public CustomerProjection(
      CustomerId id,
      CustomerName name,
      CustomerPhoneNumber phoneNumber, // NOSONAR
      CustomerEmail email,
      CustomerAddressId addressId,
      Integer version) {
    this(id, name, phoneNumber, email, addressId, new EntityVersion(version));
  }
}
