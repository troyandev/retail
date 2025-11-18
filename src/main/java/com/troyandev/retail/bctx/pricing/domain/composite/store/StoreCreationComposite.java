package com.troyandev.retail.bctx.pricing.domain.composite.store;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreActive;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreDescription;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StorePhoneNumber;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreType;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.domain.model.image.ImageKey;

public record StoreCreationComposite(
    @Valid @NotNull StoreName name,
    @Valid @NotNull StoreDescription description,
    @Valid @NotNull StoreActive isActive,
    @Valid @NotNull ImageKey imageKey,
    @Valid @NotNull StorePhoneNumber phoneNumber,
    @Valid @NotNull StoreType type)
    implements CompositeDomainObject {}
