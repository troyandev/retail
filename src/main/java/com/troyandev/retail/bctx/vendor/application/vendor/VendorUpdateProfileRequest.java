package com.troyandev.retail.bctx.vendor.application.vendor;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorName;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorPhoneNumber;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.security.user.UserFullName;

public record VendorUpdateProfileRequest(
    @Valid @NotNull UserFullName userFullName,
    @Valid @NotNull EntityVersion userVersion,
    @Valid @NotNull VendorName vendorName,
    @Valid @NotNull VendorPhoneNumber phoneNumber,
    @Valid @NotNull EntityVersion vendorVersion)
    implements CompositeApplicationObject {}
