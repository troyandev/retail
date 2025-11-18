package com.troyandev.retail.bctx.orders.domain.model.order;

import static com.troyandev.retail.bctx.orders.domain.model.order.QOrder.order;
import static com.troyandev.retail.bctx.orders.domain.model.store_order.QStoreOrder.storeOrder;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.troyandev.retail.bctx.orders.domain.composite.OrderDateAndCustomerIdProjection;
import com.troyandev.retail.bctx.orders.domain.composite.QOrderDateAndCustomerIdProjection;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderCustomerId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderVendorId;
import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;

@Repository
public class OrderRepository extends AbstractDomainRepository<Order, OrderId> {

  OrderRepository() {
    super(order, order.id);
  }

  public List<OrderId> listOrdersByCustomerId(OrderCustomerId customerId) {
    return select(order.id).where(order.customerId.eq(customerId)).fetch();
  }

  public List<StoreOrderId> listOrdersByProductOfferIds(StoreOrderVendorId vendorId) {
    return select(storeOrder.id)
        .join(storeOrder)
        .on(storeOrder.order.eq(order))
        .where(storeOrder.vendorId.eq(vendorId))
        .fetch();
  }

  public OrderDateAndCustomerIdProjection getOrderDateAndCustomerId(StoreOrderId storeOrderId) {
    return checkExistent(
        select(new QOrderDateAndCustomerIdProjection(order.orderDate, order.customerId))
            .join(storeOrder)
            .on(storeOrder.order.eq(order))
            .where(storeOrder.id.eq(storeOrderId))
            .fetchFirst(),
        storeOrderId);
  }
}
