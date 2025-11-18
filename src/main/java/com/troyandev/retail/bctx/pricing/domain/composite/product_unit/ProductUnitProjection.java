package com.troyandev.retail.bctx.pricing.domain.composite.product_unit;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitId;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitName;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record ProductUnitProjection(
    ProductUnitId id, ProductUnitName name, ProductUnitDescription description)
    implements CompositeDomainObject {

  @QueryProjection
  public ProductUnitProjection(
      ProductUnitId id,
      ProductUnitName name, // NOSONAR
      ProductUnitDescription description) {
    this.id = id;
    this.name = name;
    this.description = description;
  }
}
