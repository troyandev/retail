package com.troyandev.retail.bctx.product.application.product;

import lombok.Builder;

import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductDescription;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductId;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductName;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Builder
public record ProductWithImageUrlAppComposite(
    ProductId id,
    ProductName name,
    ProductDescription description,
    ImageKey imageKey,
    ImageUrl imageUrl)
    implements CompositeApplicationObject {}
