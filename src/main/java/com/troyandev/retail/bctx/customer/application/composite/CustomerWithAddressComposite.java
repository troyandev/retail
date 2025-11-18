package com.troyandev.retail.bctx.customer.application.composite;

import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerEmail;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerId;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerName;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerPhoneNumber;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;

public record CustomerWithAddressComposite(
    CustomerId id,
    CustomerName name,
    CustomerPhoneNumber phoneNumber,
    CustomerEmail email,
    AddressProjection address,
    EntityVersion version)
    implements CompositeApplicationObject {}
