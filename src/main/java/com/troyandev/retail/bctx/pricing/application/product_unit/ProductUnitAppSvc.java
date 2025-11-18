package com.troyandev.retail.bctx.pricing.application.product_unit;

import java.util.List;

import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.pricing.domain.composite.product_unit.ProductUnitCreationComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.product_unit.ProductUnitProjection;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.ProductUnit;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.ProductUnitFactory;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.ProductUnitRepository;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitId;
import com.troyandev.retail.core.buildingblock.application.ApplicationService;

@Service
public class ProductUnitAppSvc implements ApplicationService {

  private final ProductUnitRepository productUnitRepository;
  private final ProductUnitFactory productUnitFactory;

  ProductUnitAppSvc(
      ProductUnitRepository productUnitRepository, ProductUnitFactory productUnitFactory) {
    this.productUnitRepository = productUnitRepository;
    this.productUnitFactory = productUnitFactory;
  }

  public List<ProductUnitProjection> listAll() {
    return productUnitRepository.listAll();
  }

  public ProductUnitId create(ProductUnitCreationComposite creationComposite) {

    ProductUnit productUnit = productUnitFactory.create(creationComposite);

    return productUnitRepository.save(productUnit).getId();
  }
}
