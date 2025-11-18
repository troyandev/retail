package com.troyandev.retail.bctx.pricing.domain.composite.product_offer;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferPrice;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductName;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitName;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreAddressId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreDescription;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record ProductOfferWithUnitAndStoreProjection(
    ProductOfferProductId productId,
    ProductOfferProductName productName,
    ProductOfferDescription productDescription,
    ProductOfferDescription description,
    ProductOfferPrice price,
    ProductUnitName unitName,
    ProductUnitDescription unitDescription,
    StoreId storeId,
    StoreName storeName,
    StoreDescription storeDescription,
    StoreAddressId storeAddressId,
    StoreVendorId storeVendorId)
    implements CompositeDomainObject {

  @QueryProjection
  public ProductOfferWithUnitAndStoreProjection(// NOSONAR
      ProductOfferProductId productId,
      ProductOfferProductName productName,
      ProductOfferDescription productDescription,
      ProductOfferDescription description,
      ProductOfferPrice price,
      ProductUnitName unitName,
      ProductUnitDescription unitDescription,
      StoreId storeId,
      StoreName storeName,
      StoreDescription storeDescription,
      StoreAddressId storeAddressId,
      StoreVendorId storeVendorId) {
    this.productId = productId;
    this.productName = productName;
    this.productDescription = productDescription;
    this.description = description;
    this.price = price;
    this.unitName = unitName;
    this.unitDescription = unitDescription;
    this.storeId = storeId;
    this.storeName = storeName;
    this.storeDescription = storeDescription;
    this.storeVendorId = storeVendorId;
    this.storeAddressId = storeAddressId;
  }
}
