package com.troyandev.retail.bctx.pricing.domain.composite.delivery_option;

import lombok.Builder;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionDescription;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionName;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionPrice;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;

@Builder
public record UpdateDeliveryOptionComposite(
    @Valid @NotNull DeliveryOptionId id,
    @Valid @NotNull DeliveryOptionName name,
    @Valid @NotNull DeliveryOptionPrice price,
    @Valid DeliveryOptionDescription description,
    @Valid @NotNull EntityVersion version)
    implements CompositeDomainObject {}
