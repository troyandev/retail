package com.troyandev.retail.bctx.orders.domain.model.store_order.order_item;

import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.troyandev.retail.bctx.orders.domain.model.store_order.StoreOrder;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemPrice;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductName;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferId;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferPrice;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductUnitDescription;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductUnitName;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemQuantity;
import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemStatus;
import com.troyandev.retail.core.buildingblock.domain.entity.AggregateChildDomainEntity;

@Entity
@Table(name = "order_item", schema = "orders")
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class OrderItem extends AggregateChildDomainEntity<StoreOrder> {

  @EmbeddedId private OrderItemId id;

  @ManyToOne
  @JoinColumn(name = "store_order_id", referencedColumnName = "id")
  private StoreOrder storeOrder;

  private OrderItemProductOfferId productOfferId;

  private OrderItemProductOfferPrice offerPrice;

  private OrderItemProductName productName;

  private OrderItemProductDescription productDescription;

  private OrderItemQuantity quantity;

  private OrderItemStatus status;

  private OrderItemProductId productId;

  private OrderItemProductUnitName productUnitName;

  private OrderItemProductUnitDescription productUnitDescription;

  private OrderItemProductOfferDescription productOfferDescription;

  private OrderItemPrice price;

  OrderItem(
      StoreOrder storeOrder,
      OrderItemProductOfferId productOfferId,
      OrderItemProductOfferPrice offerPrice,
      OrderItemProductName productName,
      OrderItemProductDescription productDescription,
      OrderItemQuantity quantity,
      OrderItemStatus status,
      OrderItemProductId productId,
      OrderItemProductUnitName productUnitName,
      OrderItemProductUnitDescription productUnitDescription,
      OrderItemProductOfferDescription productOfferDescription,
      OrderItemPrice price) {
    this.storeOrder = storeOrder;
    this.productOfferId = productOfferId;
    this.offerPrice = offerPrice;
    this.productName = productName;
    this.productDescription = productDescription;
    this.quantity = quantity;
    this.status = status;
    this.productId = productId;
    this.productUnitName = productUnitName;
    this.productUnitDescription = productUnitDescription;
    this.productOfferDescription = productOfferDescription;
    this.price = price;
  }

  public void setStatus(OrderItemStatus status) {
    this.status = status;
  }

  @Override
  protected StoreOrder getParent() {
    return storeOrder;
  }
}
