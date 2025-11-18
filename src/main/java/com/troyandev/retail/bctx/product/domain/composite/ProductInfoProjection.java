package com.troyandev.retail.bctx.product.domain.composite;

import lombok.Builder;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductDescription;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductId;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductName;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

@Builder
public record ProductInfoProjection(ProductId id, ProductName name, ProductDescription description)
    implements CompositeDomainObject {

  @QueryProjection
  public ProductInfoProjection(// NOSONAR
      ProductId id, ProductName name, ProductDescription description) {
    this.id = id;
    this.name = name;
    this.description = description;
  }
}
