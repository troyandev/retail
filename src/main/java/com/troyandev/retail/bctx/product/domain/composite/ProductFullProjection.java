package com.troyandev.retail.bctx.product.domain.composite;

import lombok.Builder;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductDescription;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductId;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductName;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductStoreId;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Builder
public record ProductFullProjection(
    ProductId id,
    ProductName name,
    ProductDescription description,
    ImageKey imageKey,
    ProductStoreId storeId)
    implements CompositeDomainObject {

  @QueryProjection
  public ProductFullProjection(// NOSONAR
      ProductId id,
      ProductName name,
      ProductDescription description,
      ImageKey imageKey,
      ProductStoreId storeId) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.imageKey = imageKey;
    this.storeId = storeId;
  }
}
