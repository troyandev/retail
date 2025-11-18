package com.troyandev.retail.bctx.orders.domain.model.store_order;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.jdbc.Sql;

import com.troyandev.retail.bctx.orders.domain.model.store_order.order_item.attr.OrderItemProductOfferId;
import com.troyandev.retail.test.infra.AbstractInfraTest;

class StoreOrderRepositoryInfraTest  extends AbstractInfraTest {

  
  @Autowired
  private StoreOrderRepository storeOrderRepository;

  
  @Test
  @Sql("update-store-order.sql")
  void shouldReturnTrue_whenHasOrders_givenProductOfferIdForExistingStoreOrder() {
    
    //given
    OrderItemProductOfferId givenOrderItemProductOfferId = new OrderItemProductOfferId(1);
    
    //when
    boolean actual = storeOrderRepository.hasOrders(givenOrderItemProductOfferId);
    
    //then
    assertThat(actual).isTrue();
  }
  
  @Test
  @Sql("update-store-order.sql")
  void shouldReturnTrue_whenHasOrders_givenProductOfferIdNonExistingStoreOrder() {
    
    //given
    OrderItemProductOfferId givenOrderItemProductOfferId = new OrderItemProductOfferId(3);
    
    //when
    boolean actual = storeOrderRepository.hasOrders(givenOrderItemProductOfferId);
    
    //then
    assertThat(actual).isFalse();
  }
}
