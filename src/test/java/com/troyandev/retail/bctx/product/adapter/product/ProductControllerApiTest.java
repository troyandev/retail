package com.troyandev.retail.bctx.product.adapter.product;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import io.restassured.response.Response;

import com.troyandev.retail.bctx.product.application.product.ProductWithImageUrlAppComposite;
import com.troyandev.retail.bctx.product.domain.model.product.CreateProductComposite;
import com.troyandev.retail.bctx.product.domain.model.product.Product;
import com.troyandev.retail.bctx.product.domain.model.product.ProductRepository;
import com.troyandev.retail.bctx.product.domain.model.product.ProductUpdateRequest;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductDescription;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductId;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductName;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductStoreId;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;
import com.troyandev.retail.test.api.AbstractApiTest;
import com.troyandev.retail.test.api.assertions.ResponseAssert;

class ProductControllerApiTest extends AbstractApiTest {

  @Autowired private ProductRepository productRepository;

  @Test
  @Sql("read-all-products.sql")
  void shouldReturnAllProducts_whenGetAllProducts_givenNothing() {
    // given
    ProductWithImageUrlAppComposite expectedApple =
        ProductWithImageUrlAppComposite.builder()
            .id(new ProductId(1))
            .name(new ProductName("apple"))
            .description(new ProductDescription("red apples"))
            .build();

    ProductWithImageUrlAppComposite expectedOrange =
        ProductWithImageUrlAppComposite.builder()
            .id(new ProductId(2))
            .name(new ProductName("orange"))
            .description(new ProductDescription("sweet orange"))
            .build();

    List<ProductWithImageUrlAppComposite> expectedProducts = List.of(expectedApple, expectedOrange);

    // when
    Response actual = api().get("/products");

    // then
    ResponseAssert.assertThat(actual)
        .ok()
        .asListOf(ProductWithImageUrlAppComposite.class)
        .isEqualTo(expectedProducts);
  }

  @Test
  @Sql("read-products-by-store-id.sql")
  void shouldReturnProductsForStore_whenAllProducts_givenProductStoreId() {
    // given
    ProductStoreId storeId = new ProductStoreId(1);

    ProductWithImageUrlAppComposite expectedApple =
        ProductWithImageUrlAppComposite.builder()
            .id(new ProductId(1))
            .name(new ProductName("apple"))
            .description(new ProductDescription("red apples"))
            .build();

    List<ProductWithImageUrlAppComposite> expectedProducts = List.of(expectedApple);

    // when
    Response actual = api().param("store_id", storeId).get("/products");

    // then
    ResponseAssert.assertThat(actual)
        .ok()
        .asListOf(ProductWithImageUrlAppComposite.class)
        .isEqualTo(expectedProducts);
  }

  @Test
  void shouldCreateApple_whenCreateProduct_givenProductAppleRequestWithStoreId() {
    // given
    CreateProductComposite givenRequest =
        CreateProductComposite.builder()
            .name(new ProductName("apple"))
            .description(new ProductDescription("read apple"))
            .storeId(new ProductStoreId(1))
            .build();

    Product expectedProduct =
        Product.builder()
            .name(new ProductName("apple"))
            .description(new ProductDescription("read apple"))
            .storeId(new ProductStoreId(1))
            .build();

    // when
    Response actual = api().body(givenRequest).post("/products");

    // then
    ProductId productId = ResponseAssert.assertThat(actual).ok().get(ProductId.class);

    Product actualProduct = productRepository.findById(productId);

    assertThat(actualProduct)
        .usingRecursiveComparison()
        .ignoringFields("id", "auditMetaData", "version")
        .isEqualTo(expectedProduct);
  }

  @Test
  void shouldCreateApple_whenCreateProduct_givenProductAppleRequestWithOutStoreId() {
    // given
    CreateProductComposite givenRequest =
        CreateProductComposite.builder()
            .name(new ProductName("apple"))
            .description(new ProductDescription("read apple"))
            .build();

    Product expectedProduct =
        Product.builder()
            .name(new ProductName("apple"))
            .description(new ProductDescription("read apple"))
            .build();

    // when
    Response actual = api().body(givenRequest).post("/products");

    // then
    ProductId productId = ResponseAssert.assertThat(actual).ok().get(ProductId.class);

    Product actualProduct = productRepository.findById(productId);

    assertThat(actualProduct)
        .usingRecursiveComparison()
        .ignoringFields("id", "auditMetaData", "version")
        .isEqualTo(expectedProduct);
  }

  @Test
  @Sql("update-product.sql")
  void shouldUpdateProduct_whenUpdateProduct_givenProductIdAndProductUpdateRequest() {
    // given
    ProductId productId = new ProductId(1);
    ProductUpdateRequest givenRequest =
        new ProductUpdateRequest(
            new ProductName("new product"),
            new ProductDescription("new product description"),
            new ImageKey("0000000-1234567-1234567-123456712345"),
            new EntityVersion(1));

    Product expectedProduct =
        Product.builder()
            .id(productId)
            .name(new ProductName("new product"))
            .description(new ProductDescription("new product description"))
            .storeId(new ProductStoreId(1))
            .imageKey(new ImageKey("0000000-1234567-1234567-123456712345"))
            .storeId(new ProductStoreId(1))
            .build();

    //  when
    Response actual = api().body(givenRequest).post("/products/{id}", productId);
    ResponseAssert.assertThat(actual).ok();

    Product actualProduct = productRepository.findById(productId);

    assertThat(actualProduct)
        .usingRecursiveComparison()
        .ignoringFields("auditMetaData", "version")
        .isEqualTo(expectedProduct);
  }
}
