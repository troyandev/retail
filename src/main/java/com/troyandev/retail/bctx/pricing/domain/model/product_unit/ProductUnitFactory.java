package com.troyandev.retail.bctx.pricing.domain.model.product_unit;

import org.springframework.stereotype.Component;

import com.troyandev.retail.bctx.pricing.domain.composite.product_unit.ProductUnitCreationComposite;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;

@Component
public class ProductUnitFactory implements DomainFactory {

  ProductUnitFactory() {}

  public ProductUnit create(ProductUnitCreationComposite creationComposite) {
    return new ProductUnit(creationComposite.name(), creationComposite.description());
  }
}
