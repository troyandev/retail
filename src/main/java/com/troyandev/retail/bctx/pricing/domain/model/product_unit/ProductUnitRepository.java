package com.troyandev.retail.bctx.pricing.domain.model.product_unit;

import static com.troyandev.retail.bctx.pricing.domain.model.product_unit.QProductUnit.productUnit;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.troyandev.retail.bctx.pricing.domain.composite.product_unit.ProductUnitProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.product_unit.QProductUnitProjection;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitId;
import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;

@Repository
public class ProductUnitRepository extends AbstractDomainRepository<ProductUnit, ProductUnitId> {

  ProductUnitRepository() {
    super(productUnit, productUnit.id);
  }

  public List<ProductUnitProjection> listAll() {
    return select(
            new QProductUnitProjection(productUnit.id, productUnit.name, productUnit.description))
        .fetch();
  }
}
