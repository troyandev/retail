package com.troyandev.retail.bctx.orders.domain.model.store_order;

import static com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus.AWAITING_PICKUP;
import static com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus.CANCELLED;
import static com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus.COMPLETED;
import static com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus.CONFIRMED;
import static com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus.PROCESSING;
import static com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus.SHIPPED;
import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.EnumType.STRING;
import static jakarta.persistence.FetchType.EAGER;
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
import java.util.Collections;
import java.util.List;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.ValidationException;

import com.troyandev.retail.bctx.orders.domain.model.order.Order;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderPrice;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStatus;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderStoreId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.StoreOrderVendorId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.attr.delivery.StoreOrderDelivery;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.OrderItem;
import com.troyandev.retail.core.buildingblock.domain.entity.AggregateRootDomainEntity;

@Entity
@Table(name = "store_order", schema = "orders")
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class StoreOrder extends AggregateRootDomainEntity {

  @EmbeddedId private StoreOrderId id;

  @Enumerated(STRING)
  @Column(name = "status")
  private StoreOrderStatus status;

  @Nullable private StoreOrderDescription description;

  private StoreOrderVendorId vendorId;

  private StoreOrderStoreId storeId;

  private StoreOrderPrice price;

  @OneToMany(mappedBy = "storeOrder", cascade = PERSIST, fetch = EAGER)
  private List<OrderItem> orderItems;

  @ManyToOne
  @JoinColumn(name = "order_id", referencedColumnName = "id")
  private Order order;

  private StoreOrderDelivery delivery;

  StoreOrder(
      StoreOrderStatus status,
      StoreOrderDescription description,
      StoreOrderVendorId vendorId,
      StoreOrderStoreId storeId,
      Order order,
      StoreOrderDelivery delivery) {
    this.status = requireNonNull(status);
    this.vendorId = requireNonNull(vendorId);
    this.storeId = requireNonNull(storeId);
    this.order = requireNonNull(order);
    this.delivery = requireNonNull(delivery);
    this.price = new StoreOrderPrice(ZERO);

    this.description = description;
    this.orderItems = new ArrayList<>();
  }

  public List<OrderItem> getOrderItems() {
    return enableChildModifications(orderItems);
  }

  /**
   * Change store order status to the given status. If Store Order is completed or cancelled its
   * state should be completed or cancelled with no possibility to change back (for initial
   * simplicity)
   *
   * @throws ValidationException in case the status can't be changed
   */
  public void changeStatus(StoreOrderStatus status) {

    List<StoreOrderStatus> availableStatuses = getAvailableStatuses();

    if (!availableStatuses.contains(status)) {
      throw new ValidationException(
          "SotreOrder status can't be changed to "
              + status
              + ", as current status is "
              + this.status
              + " and possible statuses are: "
              + String.join(", ", availableStatuses.stream().map(StoreOrderStatus::name).toList()));
    }
    this.status = status;
  }

  public List<StoreOrderStatus> getAvailableStatuses() {

    return switch (status) {
      case PENDING -> List.of(CONFIRMED, CANCELLED);

      case CONFIRMED -> List.of(PROCESSING);

      case PROCESSING -> List.of(AWAITING_PICKUP, SHIPPED);

      case AWAITING_PICKUP -> List.of(COMPLETED);

      case SHIPPED -> List.of(COMPLETED);

      default -> Collections.emptyList();
    };
  }

  public void addOrderItemAndUpdateTotalPrice(OrderItem orderItem) {

    this.orderItems.add(orderItem);

    BigDecimal orderItemPrice = orderItem.getPrice().value().setScale(2);

    this.price = new StoreOrderPrice(this.price.value().add(orderItemPrice).setScale(2, HALF_UP));
  }
}
