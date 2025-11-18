package com.troyandev.retail.bctx.pricing.application.product_offer;

import lombok.Builder;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferId;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

@Builder
public record SetProductOffersReadOnlyRequest(@Valid @NotNull List<ProductOfferId> productOfferIds)
    implements CompositeDomainObject {}
