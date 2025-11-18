package com.troyandev.retail.bctx.orders.domain.model.order;

import static jakarta.persistence.CascadeType.PERSIST;
import static java.math.BigDecimal.ZERO;
import static java.math.RoundingMode.HALF_UP;
import static java.util.Objects.requireNonNull;
import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.annotation.Nullable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderCustomerId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDateTime;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderDescription;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderId;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderPrice;
import com.troyandev.retail.bctx.orders.domain.model.order.attr.OrderStatus;
import com.troyandev.retail.bctx.orders.domain.model.store_order.StoreOrder;
import com.troyandev.retail.core.buildingblock.domain.entity.AuditDomainEntity;

@Entity
@Table(name = "order", schema = "orders")
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class Order extends AuditDomainEntity {

  @EmbeddedId private OrderId id;

  private OrderCustomerId customerId;

  @Nullable private OrderDateTime orderDate;

  @Nullable private OrderStatus status;

  @Nullable private OrderDescription description;

  private OrderPrice price;

  @OneToMany(mappedBy = "order", cascade = PERSIST)
  private List<StoreOrder> storeOrders;

  Order(
      OrderCustomerId customerId,
      OrderDateTime orderDate,
      OrderStatus status,
      OrderDescription description) {
    this.customerId = requireNonNull(customerId);
    this.orderDate = orderDate;
    this.status = status;
    this.description = description;
    this.storeOrders = new ArrayList<>();
    this.price = new OrderPrice(ZERO);
  }

  public void addStoreOrderAndCalculatePrice(StoreOrder storeOrder) {

    this.storeOrders.add(storeOrder);

    BigDecimal totalOrderPrice = storeOrder.getPrice().value();

    this.price = new OrderPrice(this.price.value().add(totalOrderPrice).setScale(2, HALF_UP));
  }
}
