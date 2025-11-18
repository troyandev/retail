package com.troyandev.retail.bctx.pricing.adapter.product_unit;

import static com.troyandev.retail.test.api.assertions.ResponseAssert.assertThat;

import org.junit.jupiter.api.Test;

import io.restassured.response.Response;

import com.troyandev.retail.bctx.pricing.domain.composite.product_unit.ProductUnitCreationComposite;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitId;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitName;
import com.troyandev.retail.test.api.AbstractApiTest;

class ProductUnitControllerApiTest extends AbstractApiTest {

  /**
   * This test verifies that a product unit can be created successfully when a valid.
   *
   * @see ProductUnitController#addProductUnit(ProductUnitCreationComposite)
   */
  @Test
  void shouldCreatAddress_whenAddAddress_givenAddressCreationComposite() {
    // given
    ProductUnitCreationComposite givenProductUnitCreationComposite =
        new ProductUnitCreationComposite(
            new ProductUnitName("kg"), new ProductUnitDescription("Kilograms"));
    // when

    Response actual = api().body(givenProductUnitCreationComposite).post("/product-unit");

    // then

    assertThat(actual).ok().as(ProductUnitId.class).extracting(ProductUnitId::value).isNotNull();
  }
}
