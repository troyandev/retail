package com.troyandev.retail.bctx.product.adapter;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Hidden;

import com.troyandev.retail.bctx.product.application.product.ProductAppSvc;
import com.troyandev.retail.bctx.product.domain.composite.ProductFullProjection;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@Hidden
public class InternalProductController implements ApiController {

  private final ProductAppSvc productAppSvc;

  InternalProductController(ProductAppSvc productAppSvc) {
    this.productAppSvc = productAppSvc;
  }

  public ProductFullProjection findById(@Valid @NotNull ProductId id) {
    return productAppSvc.getProductFullProjection(id);
  }
}
