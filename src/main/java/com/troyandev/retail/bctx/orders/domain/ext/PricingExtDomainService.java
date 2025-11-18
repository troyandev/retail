package com.troyandev.retail.bctx.orders.domain.ext;

import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferId;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferForOrderProjection;
import com.troyandev.retail.core.buildingblock.domain.DomainExternalService;

public interface PricingExtDomainService extends DomainExternalService {

  ProductOfferForOrderProjection getProductOfferVendorStoreIds(
      OrderItemProductOfferId productOfferIds);
}
