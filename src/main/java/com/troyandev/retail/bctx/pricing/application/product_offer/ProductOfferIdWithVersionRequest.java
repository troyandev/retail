package com.troyandev.retail.bctx.pricing.application.product_offer;

import lombok.Builder;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferId;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;

@Builder
public record ProductOfferIdWithVersionRequest(
    @Valid @NotNull ProductOfferId id, @Valid @NotNull EntityVersion version)
    implements CompositeDomainObject {}
