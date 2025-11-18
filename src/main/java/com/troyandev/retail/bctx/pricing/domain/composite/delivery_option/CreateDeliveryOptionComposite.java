package com.troyandev.retail.bctx.pricing.domain.composite.delivery_option;

import lombok.Builder;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionDescription;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionName;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionPrice;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

@Builder
public record CreateDeliveryOptionComposite(
    @Valid @NotNull DeliveryOptionName name,
    @Valid @NotNull DeliveryOptionPrice price,
    @Valid DeliveryOptionDescription description)
    implements CompositeDomainObject {}
