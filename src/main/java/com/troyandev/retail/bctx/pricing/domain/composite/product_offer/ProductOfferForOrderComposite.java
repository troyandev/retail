package com.troyandev.retail.bctx.pricing.domain.composite.product_offer;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferPrice;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductName;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitName;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record ProductOfferForOrderComposite(
    ProductOfferDescription description,
    ProductOfferPrice price,
    ProductUnitName unitName,
    ProductUnitDescription unitDescription,
    ProductOfferProductId productId,
    ProductOfferProductName productName,
    ProductOfferProductDescription productDescription)
    implements CompositeDomainObject {

  @QueryProjection
  public ProductOfferForOrderComposite(
      ProductOfferDescription description,
      ProductOfferPrice price,
      ProductUnitName unitName,
      ProductUnitDescription unitDescription,
      ProductOfferProductId productId,
      ProductOfferProductName productName,
      ProductOfferProductDescription productDescription) {
    this.description = description;
    this.price = price;
    this.unitName = unitName;
    this.unitDescription = unitDescription;

    this.productId = productId;
    this.productName = productName;
    this.productDescription = productDescription;
  }
}
