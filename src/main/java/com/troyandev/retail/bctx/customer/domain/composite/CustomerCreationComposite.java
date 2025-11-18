package com.troyandev.retail.bctx.customer.domain.composite;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerAddressId;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerEmail;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerName;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerPhoneNumber;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record CustomerCreationComposite(
    @Valid @NotNull CustomerName name,
    @Valid @NotNull CustomerPhoneNumber phoneNumber,
    @Valid @NotNull CustomerEmail email,
    @Valid @NotNull CustomerAddressId addressId)
    implements CompositeDomainObject {}
