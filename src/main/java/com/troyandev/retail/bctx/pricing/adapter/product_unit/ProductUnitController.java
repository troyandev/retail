package com.troyandev.retail.bctx.pricing.adapter.product_unit;

import java.util.List;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.troyandev.retail.bctx.pricing.application.product_unit.ProductUnitAppSvc;
import com.troyandev.retail.bctx.pricing.domain.composite.product_unit.ProductUnitCreationComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.product_unit.ProductUnitProjection;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@RequestMapping("product-unit")
public class ProductUnitController implements ApiController {

  private final ProductUnitAppSvc productUnitAppSvc;

  ProductUnitController(ProductUnitAppSvc productUnitAppSvc) {
    this.productUnitAppSvc = productUnitAppSvc;
  }

  @GetMapping
  public List<ProductUnitProjection> listAll() {
    return productUnitAppSvc.listAll();
  }

  @PostMapping
  @Transactional
  public ProductUnitId addProductUnit(
      @RequestBody @Valid ProductUnitCreationComposite creationComposite) {
    return productUnitAppSvc.create(creationComposite);
  }
}
