package com.troyandev.retail.bctx.pricing.application.store;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreCreationComposite;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorCreationComposite;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;

public record StoreAdressVendorCreationRequest(
    @Valid @NotNull StoreCreationComposite store,
    @Valid @NotNull AddressCreationComposite address,
    @Valid @NotNull VendorCreationComposite vendor)
    implements CompositeApplicationObject {}
