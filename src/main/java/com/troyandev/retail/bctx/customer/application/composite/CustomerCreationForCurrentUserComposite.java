package com.troyandev.retail.bctx.customer.application.composite;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerName;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerPhoneNumber;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;

public record CustomerCreationForCurrentUserComposite(
    @Valid @NotNull CustomerName name,
    @Valid @NotNull CustomerPhoneNumber phoneNumber,
    @Valid @NotNull AddressCreationComposite address)
    implements CompositeApplicationObject {}
