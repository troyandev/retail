package com.troyandev.retail.bctx.product.domain.model.product;

import lombok.Builder;

import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductDescription;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductName;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductStoreId;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Builder
public record CreateProductComposite(
    @Valid @NotNull ProductName name,
    @Valid @Nullable ProductDescription description,
    @Valid @Nullable ImageKey imageKey,
    @Valid @Nullable ProductStoreId storeId)
    implements CompositeDomainObject {}
