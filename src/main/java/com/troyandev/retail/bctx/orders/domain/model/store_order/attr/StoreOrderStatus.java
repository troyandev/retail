package com.troyandev.retail.bctx.orders.domain.model.store_order.attr;

import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

public enum StoreOrderStatus implements DomainAttribute {

  /**
   * The order has been created but not yet processed. This is the initial state right after the
   * customer places the order.
   */
  PENDING,

  /**
   * The order has been acknowledged and confirmed by the seller. It is now ready for processing.
   */
  CONFIRMED,

  /** The order is being prepared, packed, or processed for shipping. */
  PROCESSING,

  /**
   * The order has been handed over to the delivery service and is on its way to the destination.
   */
  SHIPPED,

  /** The order is ready for pickup (if the customer chose in-store or location-based pickup). */
  AWAITING_PICKUP,

  /** The order has been successfully delivered to the customer. */
  COMPLETED,

  /** The order was canceled before completion by either the customer or the seller. */
  CANCELLED
}
