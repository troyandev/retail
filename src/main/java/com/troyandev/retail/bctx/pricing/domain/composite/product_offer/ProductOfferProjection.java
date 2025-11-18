package com.troyandev.retail.bctx.pricing.domain.composite.product_offer;

import lombok.Builder;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferActive;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferPrice;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductName;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferReadOnly;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitId;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitName;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;
import com.troyandev.retail.core.buildingblock.domain.entity.EntityVersion;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Builder
public record ProductOfferProjection(
    ProductOfferId id,
    ProductOfferDescription description,
    ProductOfferPrice price,
    ProductOfferProductId productId,
    ProductOfferProductName productName,
    ProductOfferProductDescription productDescription,
    ImageKey imageKey,
    StoreId storeId,
    StoreName storeName,
    StoreVendorId vendorId,
    ProductUnitId unitId,
    ProductUnitName unitName,
    ProductUnitDescription unitDescription,
    ProductOfferActive active,
    EntityVersion version,
    ProductOfferReadOnly readOnly)
    implements CompositeDomainObject {

  @QueryProjection
  public ProductOfferProjection(
      ProductOfferId id,
      ProductOfferDescription description,
      ProductOfferPrice price,
      ProductOfferProductId productId,
      ProductOfferProductName productName,
      ProductOfferProductDescription productDescription,
      ImageKey imageKey,
      StoreId storeId,
      StoreName storeName,
      StoreVendorId vendorId,
      ProductUnitId unitId,
      ProductUnitName unitName,
      ProductUnitDescription unitDescription,
      ProductOfferActive active,
      Integer version,
      ProductOfferReadOnly readOnly) {
    this(
        id,
        description,
        price,
        productId,
        productName,
        productDescription,
        imageKey,
        storeId,
        storeName,
        vendorId,
        unitId,
        unitName,
        unitDescription,
        active,
        new EntityVersion(version),
        readOnly);
  }
}
