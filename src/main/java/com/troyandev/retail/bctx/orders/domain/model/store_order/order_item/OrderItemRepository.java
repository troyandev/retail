package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item;

import static com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.QOrderItem.orderItem;

import org.springframework.stereotype.Repository;

import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemId;
import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;

@Repository
public class OrderItemRepository extends AbstractDomainRepository<OrderItem, OrderItemId> {

  protected OrderItemRepository() {
    super(orderItem, orderItem.id);
  }
}
