package com.troyandev.retail.bctx.pricing.domain.composite.product_offer;

import lombok.Builder;

import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferPrice;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Builder
public record UpdateProductOfferComposite(
    @Valid @NotNull ProductOfferId id,
    @Valid @NotNull EntityVersion version,
    @Valid @NotNull ProductOfferProductId productId,
    @Valid ProductOfferDescription productOfferDescription,
    @Valid @NotNull ProductOfferPrice price,
    @Valid @NotNull ProductUnitId unitId,
    @Valid @NotNull StoreId storeId,
    @Valid @Nullable ImageKey imageKey)
    implements CompositeDomainObject {}
