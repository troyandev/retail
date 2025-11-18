package com.troyandev.retail.bctx.product.application.product;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.product.domain.composite.ProductFullProjection;
import com.troyandev.retail.bctx.product.domain.model.product.CreateProductComposite;
import com.troyandev.retail.bctx.product.domain.model.product.Product;
import com.troyandev.retail.bctx.product.domain.model.product.ProductFactory;
import com.troyandev.retail.bctx.product.domain.model.product.ProductRepository;
import com.troyandev.retail.bctx.product.domain.model.product.ProductUpdateRequest;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductId;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductStoreId;
import com.troyandev.retail.core.application.image.ImageExtSvc;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.application.ApplicationService;

@Service
public class ProductAppSvc implements ApplicationService {

  private final ProductRepository productRepository;
  private final ProductFactory productFactory;
  private final ProductMapper productMapper;
  private final ImageExtSvc imageService;

  ProductAppSvc(
      ProductRepository productRepository,
      ProductFactory productFactory,
      ProductMapper productMapper,
      ImageExtSvc imageService) {
    this.productRepository = productRepository;
    this.productFactory = productFactory;
    this.productMapper = productMapper;
    this.imageService = imageService;
  }

  public List<ProductWithImageUrlAppComposite> listAllProducts() {
    return productRepository.listAllProducts().stream()
        .map(this::mapToProductWithImageUrlAppComposite)
        .toList();
  }

  public List<ProductWithImageUrlAppComposite> listProducts(ProductStoreId productStoreId) {
    return productRepository.listProducts(productStoreId).stream()
        .map(this::mapToProductWithImageUrlAppComposite)
        .toList();
  }

  public ProductWithImageUrlAppComposite mapToProductWithImageUrlAppComposite(
      ProductFullProjection productComposite) {

    Optional<ImageUrl> imageUrl = imageService.getImageUrl(productComposite.imageKey());

    return productMapper.toProductAppComposite(productComposite, imageUrl.orElse(null));
  }

  public ProductId createProduct(CreateProductComposite request) {
    Product product = productFactory.createProduct(request);
    productRepository.save(product);
    return product.getId();
  }

  public ProductId updateProduct(ProductId productId, ProductUpdateRequest request) {
    Product product = productRepository.findById(productId, request.version());
    product.update(request.name(), request.description(), request.imageKey());
    return product.getId();
  }

  public ProductFullProjection getProductFullProjection(ProductId id) {
    return productRepository.findProductFullById(id);
  }
}
