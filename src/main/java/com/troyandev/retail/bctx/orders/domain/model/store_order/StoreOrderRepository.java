package com.troyandev.retail.bctx.orders.domain.model.store_order;

import static com.troyandev.retail.bctx.orders.domain.model.store_order.QStoreOrder.storeOrder;
import static com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.QOrderItem.orderItem;

import org.springframework.stereotype.Repository;

import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferId;
import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;

@Repository
public class StoreOrderRepository extends AbstractDomainRepository<StoreOrder, StoreOrderId> {

  StoreOrderRepository() {
    super(storeOrder, storeOrder.id);
  }

  public boolean hasOrders(OrderItemProductOfferId productOfferId) {
    return select(storeOrder.id)
            .join(orderItem)
            .on(orderItem.storeOrder.eq(storeOrder))
            .where(orderItem.productOfferId.eq(productOfferId))
            .fetchFirst()
        != null;
  }
}
