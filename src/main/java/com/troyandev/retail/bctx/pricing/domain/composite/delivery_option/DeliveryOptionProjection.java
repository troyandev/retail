package com.troyandev.retail.bctx.pricing.domain.composite.delivery_option;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionDescription;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionName;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionPrice;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record DeliveryOptionProjection(
    DeliveryOptionId id,
    DeliveryOptionName name,
    DeliveryOptionDescription description,
    DeliveryOptionPrice price)
    implements CompositeDomainObject {

  @QueryProjection
  public DeliveryOptionProjection(
      DeliveryOptionId id,
      DeliveryOptionName name, // NOSONAR
      DeliveryOptionDescription description,
      DeliveryOptionPrice price) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.price = price;
  }
}
