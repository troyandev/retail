package com.troyandev.retail.bctx.product.domain.model.product;

import org.springframework.stereotype.Component;

import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;

@Component
public class ProductFactory implements DomainFactory {

  ProductFactory() {}

  public Product createProduct(CreateProductComposite createProductRequest) {
    return new Product(
        createProductRequest.name(),
        createProductRequest.description(),
        createProductRequest.imageKey(),
        createProductRequest.storeId());
  }
}
