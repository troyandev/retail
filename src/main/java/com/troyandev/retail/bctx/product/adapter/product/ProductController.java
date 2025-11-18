package com.troyandev.retail.bctx.product.adapter.product;

import java.util.List;

import jakarta.annotation.Nullable;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.troyandev.retail.bctx.product.application.product.ProductAppSvc;
import com.troyandev.retail.bctx.product.application.product.ProductWithImageUrlAppComposite;
import com.troyandev.retail.bctx.product.domain.model.product.CreateProductComposite;
import com.troyandev.retail.bctx.product.domain.model.product.ProductUpdateRequest;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductId;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductStoreId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@RequestMapping("/products")
public class ProductController implements ApiController {

  private final ProductAppSvc productAppSvc;

  ProductController(ProductAppSvc productAppSvc) {
    this.productAppSvc = productAppSvc;
  }

  @GetMapping
  public List<ProductWithImageUrlAppComposite> getAllProducts(
      @RequestParam("store_id") @Nullable @Valid ProductStoreId productStoreId) {
    if (productStoreId == null) {
      return productAppSvc.listAllProducts();
    } else {
      return productAppSvc.listProducts(productStoreId);
    }
  }

  @PostMapping
  @Transactional
  public ProductId createProduct(@RequestBody @Valid @NotNull CreateProductComposite request) {
    return productAppSvc.createProduct(request);
  }

  @PostMapping("/{id}")
  @Transactional
  public ProductId updateProduct(
      @PathVariable @Valid @NotNull ProductId id,
      @RequestBody @Valid @NotNull ProductUpdateRequest request) {
    return productAppSvc.updateProduct(id, request);
  }
}
