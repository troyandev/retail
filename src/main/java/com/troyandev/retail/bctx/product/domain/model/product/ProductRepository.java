package com.troyandev.retail.bctx.product.domain.model.product;

import static com.troyandev.retail.bctx.product.domain.model.product.QProduct.product;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Repository;

import com.troyandev.retail.bctx.product.domain.composite.ProductFullProjection;
import com.troyandev.retail.bctx.product.domain.composite.ProductInfoProjection;
import com.troyandev.retail.bctx.product.domain.composite.QProductFullProjection;
import com.troyandev.retail.bctx.product.domain.composite.QProductInfoProjection;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductId;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductStoreId;
import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;

@Repository
public class ProductRepository extends AbstractDomainRepository<Product, ProductId> {

  ProductRepository() {
    super(product, product.id);
  }

  public List<ProductInfoProjection> listProductByIds(Set<ProductId> productIds) {
    return select(new QProductInfoProjection(product.id, product.name, product.description))
        .where(product.id.in(productIds))
        .fetch();
  }

  public List<ProductFullProjection> listAllProducts() {
    return select(
            new QProductFullProjection(
                product.id, product.name, product.description, product.imageKey, product.storeId))
        .fetch();
  }

  public ProductInfoProjection findProductById(ProductId productId) {
    return checkExistent(
        select(new QProductInfoProjection(product.id, product.name, product.description))
            .where(product.id.eq(productId))
            .fetchOne(),
        productId);
  }

  public ProductFullProjection findProductFullById(ProductId productId) {
    return checkExistent(
        select(
                new QProductFullProjection(
                    product.id,
                    product.name,
                    product.description,
                    product.imageKey,
                    product.storeId))
            .where(product.id.eq(productId))
            .fetchOne(),
        productId);
  }

  public List<ProductFullProjection> listProducts(ProductStoreId productStoreId) {
    return select(
            new QProductFullProjection(
                product.id, product.name, product.description, product.imageKey, product.storeId))
        .where(product.storeId.eq(productStoreId))
        .fetch();
  }
}
