package com.troyandev.retail.bctx.pricing.domain.model.delivery_option;

import static com.troyandev.retail.bctx.pricing.domain.model.delivery_option.QDeliveryOption.deliveryOption;
import static com.troyandev.retail.bctx.pricing.domain.model.store.QStore.store;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.DeliveryOptionProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.QDeliveryOptionProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.store.QStoreDeliveryOptionProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreDeliveryOptionProjection;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;

@Repository
public class DeliveryOptionRepository
    extends AbstractDomainRepository<DeliveryOption, DeliveryOptionId> {

  protected DeliveryOptionRepository() {
    super(deliveryOption, deliveryOption.id);
  }

  public List<StoreDeliveryOptionProjection> list(StoreId storeId) {
    return select(
            new QStoreDeliveryOptionProjection(
                deliveryOption.id,
                deliveryOption.name,
                deliveryOption.description,
                deliveryOption.price,
                store.id))
        .join(store)
        .on(store.deliveryOptions.contains(deliveryOption))
        .where(store.id.eq(storeId))
        .fetch();
  }

  public DeliveryOptionProjection getDeliveryOption(DeliveryOptionId id) {
    return select(
            new QDeliveryOptionProjection(
                deliveryOption.id,
                deliveryOption.name,
                deliveryOption.description,
                deliveryOption.price))
        .where(deliveryOption.id.eq(id))
        .fetchOne();
  }
}
