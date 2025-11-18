package com.troyandev.retail.bctx.pricing.application.store;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreActive;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreDescription;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StorePhoneNumber;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreType;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;

public record StoreUpdateRequest(
    @Valid @NotNull StoreName name,
    @Valid @NotNull StoreDescription description,
    @Valid @NotNull StorePhoneNumber phoneNumber,
    @Valid @NotNull EntityVersion version,
    @Valid @NotNull StoreActive active,
    @Valid @NotNull ImageKey imageKey,
    @Valid @NotNull StoreType type)
    implements CompositeApplicationObject {}
