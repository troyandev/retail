package com.troyandev.retail.bctx.vendor.domain.composite;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorName;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorPhoneNumber;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record VendorCreationComposite(
    @Valid @NotNull VendorName name,
    @Valid @NotNull VendorPhoneNumber phoneNumber,
    @Valid @NotNull VendorEmail email)
    implements CompositeDomainObject {}
