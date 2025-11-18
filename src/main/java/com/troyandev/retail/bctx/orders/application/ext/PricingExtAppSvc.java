package com.troyandev.retail.bctx.orders.application.ext;

import java.util.List;

import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStoreId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferId;
import com.troyandev.retail.bctx.pricing.application.store.StoreAppComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferForOrderComposite;
import com.troyandev.retail.core.buildingblock.application.ApplicationExternalService;

public interface PricingExtAppSvc extends ApplicationExternalService {

  public ProductOfferForOrderComposite getProductOfferForOrder(
      OrderItemProductOfferId productOfferId);

  public List<StoreAppComposite> getStoreDetails(List<StoreOrderStoreId> ids);

  public void setProductOffersReadOnly(List<OrderItemProductOfferId> ids);
}
