package com.troyandev.retail.bctx.product.domain.model.product;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import com.troyandev.retail.bctx.product.domain.composite.ProductFullProjection;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductDescription;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductId;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductName;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductStoreId;
import com.troyandev.retail.core.domain.model.image.ImageKey;
import com.troyandev.retail.test.infra.AbstractInfraTest;

class ProductRepositoryInfraTest extends AbstractInfraTest {

  @Autowired private ProductRepository productRepository;

  @Test
  @Sql("update-product.sql")
  void shouldReturnApple_whenFindById_givenId() {
    // given
    ProductId givenProductId = new ProductId(1);

    Product expectedProduct =
        Product.builder()
            .id(givenProductId)
            .name(new ProductName("apple"))
            .description(new ProductDescription("red apples"))
            .imageKey(new ImageKey("8a47d0d4-bd10-4ee8-af8e-0c0a62b88422"))
            .build();

    // when
    Product actual = productRepository.findById(givenProductId);

    // then
    assertThat(actual)
        .usingRecursiveComparison()
        .ignoringFields("version", "auditMetaData")
        .isEqualTo(expectedProduct);
  }

  @Test
  @Sql("read-all-products.sql")
  void shouldReturnProductList_whenListAllProducts_givenNothing() {
    // given
    ProductFullProjection expectedApple =
        ProductFullProjection.builder()
            .id(new ProductId(1))
            .name(new ProductName("apple"))
            .description(new ProductDescription("red apples"))
            .build();

    ProductFullProjection expectedOrange =
        ProductFullProjection.builder()
            .id(new ProductId(2))
            .name(new ProductName("orange"))
            .description(new ProductDescription("sweet orange"))
            .build();

    List<ProductFullProjection> expectedProducts = List.of(expectedApple, expectedOrange);

    // when
    List<ProductFullProjection> actual = productRepository.listAllProducts();

    // then
    assertThat(actual).usingRecursiveComparison().isEqualTo(expectedProducts);
  }

  @Test
  @Sql("read-products-by-store-id.sql")
  void shouldReturnProductList_whenListProducts_givenProductStoreId() {
    // given

    ProductStoreId givenStoreId = new ProductStoreId(1);

    ProductFullProjection expectedApple =
        ProductFullProjection.builder()
            .id(new ProductId(1))
            .name(new ProductName("apple"))
            .description(new ProductDescription("red apples"))
            .storeId(new ProductStoreId(1))
            .build();

    List<ProductFullProjection> expectedProducts = List.of(expectedApple);

    // when
    List<ProductFullProjection> actual = productRepository.listProducts(givenStoreId);

    // then
    assertThat(actual).usingRecursiveComparison().isEqualTo(expectedProducts);
  }
}
