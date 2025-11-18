package com.troyandev.retail.bctx.pricing.domain.composite.store;

import lombok.Builder;

import com.querydsl.core.annotations.QueryProjection;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionDescription;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionName;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionPrice;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

@Builder
public record StoreDeliveryOptionProjection(
    DeliveryOptionId id,
    DeliveryOptionName name,
    DeliveryOptionDescription description,
    DeliveryOptionPrice price,
    StoreId storeId)
    implements CompositeDomainObject {

  @QueryProjection
  public StoreDeliveryOptionProjection(
      DeliveryOptionId id,
      DeliveryOptionName name, // NOSONAR
      DeliveryOptionDescription description,
      DeliveryOptionPrice price,
      StoreId storeId) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.price = price;
    this.storeId = storeId;
  }
}
