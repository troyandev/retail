package com.troyandev.retail.bctx.product.domain.model.product;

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

import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductDescription;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductId;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductName;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductStoreId;
import com.troyandev.retail.core.buildingblock.domain.entity.AuditDomainEntity;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Entity
@Table(name = "product", schema = "product")
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class Product extends AuditDomainEntity {

  @EmbeddedId private ProductId id;

  private ProductName name;

  @Nullable private ProductDescription description;

  @Nullable private ProductStoreId storeId;

  @Nullable private ImageKey imageKey;

  Product(
      ProductName name, ProductDescription description, ImageKey imageKey, ProductStoreId storeId) {
    this.name = requireNonNull(name);
    this.description = description;
    this.imageKey = imageKey;
    this.storeId = storeId;
  }

  public void update(ProductName name, ProductDescription description, ImageKey imageKey) {
    this.name = requireNonNull(name);
    this.description = description;
    this.imageKey = imageKey;
  }
}
