package com.troyandev.retail.bctx.pricing.domain.composite.product_offer;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferPrice;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductName;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitName;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record ProductOfferForOrderProjection(
    ProductOfferId productOfferId,
    ProductOfferProductId productId,
    ProductOfferProductName productName,
    ProductOfferProductDescription productDescription,
    ProductOfferDescription description,
    ProductUnitName unitName,
    ProductUnitDescription unitDescription,
    ProductOfferPrice price)
    implements CompositeDomainObject {

  @QueryProjection
  public ProductOfferForOrderProjection(
      ProductOfferId productOfferId,
      ProductOfferProductId productId,
      ProductOfferProductName productName,
      ProductOfferProductDescription productDescription,
      ProductOfferDescription description,
      ProductUnitName unitName,
      ProductUnitDescription unitDescription,
      ProductOfferPrice price) {
    this.productOfferId = productOfferId;
    this.productId = productId;
    this.productName = productName;
    this.productDescription = productDescription;
    this.price = price;
    this.description = description;
    this.unitName = unitName;
    this.unitDescription = unitDescription;
  }
}
