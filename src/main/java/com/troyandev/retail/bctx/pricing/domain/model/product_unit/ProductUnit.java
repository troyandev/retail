package com.troyandev.retail.bctx.pricing.domain.model.product_unit;

import static java.util.Objects.requireNonNull;
import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import jakarta.annotation.Nullable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitId;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitName;
import com.troyandev.retail.core.buildingblock.domain.entity.AuditDomainEntity;

@Entity
@Table(name = "PRODUCT_UNIT", schema = "PRICING")
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class ProductUnit extends AuditDomainEntity {

  @EmbeddedId private ProductUnitId id;

  private ProductUnitName name;

  @Nullable private ProductUnitDescription description;

  ProductUnit(ProductUnitName name, ProductUnitDescription description) {
    this.name = requireNonNull(name);
    this.description = description;
  }
}
