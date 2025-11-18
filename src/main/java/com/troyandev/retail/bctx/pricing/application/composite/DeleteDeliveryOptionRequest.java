package com.troyandev.retail.bctx.pricing.application.composite;

import lombok.Builder;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;

@Builder
public record DeleteDeliveryOptionRequest(
    @Valid @NotNull DeliveryOptionId id, @Valid @NotNull EntityVersion version)
    implements CompositeApplicationObject {}
