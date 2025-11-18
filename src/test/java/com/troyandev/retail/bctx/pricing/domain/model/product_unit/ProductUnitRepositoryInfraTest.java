package com.troyandev.retail.bctx.pricing.domain.model.product_unit;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitId;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitName;
import com.troyandev.retail.test.infra.AbstractInfraTest;

class ProductUnitRepositoryInfraTest extends AbstractInfraTest {

  @Autowired private ProductUnitRepository productUnitRepository;

  @Test
  @Sql("update-product-unit.sql")
  void shouldReturnKg_whenFindById_givenId() {
    // given
    ProductUnitId givenProductUnitId = new ProductUnitId(1);
    ProductUnit expeProductUnit =
        ProductUnit.builder()
            .id(givenProductUnitId)
            .name(new ProductUnitName("kg"))
            .description(new ProductUnitDescription("Kilograms"))
            .build();

    // when
    ProductUnit actual = productUnitRepository.findById(givenProductUnitId);

    // then
    assertThat(actual)
        .usingRecursiveComparison()
        .ignoringFields("version", "auditMetaData")
        .isEqualTo(expeProductUnit);
  }
}
