package com.troyandev.retail.bctx.pricing.domain.model.store;

import static com.troyandev.retail.bctx.pricing.domain.model.store.QStore.store;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.querydsl.jpa.JPQLQuery;
import com.troyandev.retail.bctx.pricing.domain.composite.store.QStoreProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreProjection;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;

@Repository
public class StoreRepository extends AbstractDomainRepository<Store, StoreId> {

  StoreRepository() {
    super(store, store.id);
  }

  public List<StoreProjection> findAll() {
    return selectStore().fetch();
  }

  public List<StoreProjection> findByIds(List<StoreId> ids) {
    return selectStore().where(store.id.in(ids)).fetch();
  }

  public StoreProjection findStoreById(StoreId id) {
    return checkExistent(selectStore().where(store.id.eq(id)).fetchOne(), id);
  }

  public boolean exists(StoreId storeId) {
    return select(store.id).where(store.id.eq(storeId)).fetchOne() != null;
  }

  public List<StoreProjection> listStores(StoreVendorId vendorId) {
    return selectStore().where(store.vendorId.eq(vendorId)).fetch();
  }

  private JPQLQuery<StoreProjection> selectStore() {
    return select(
        new QStoreProjection(
            store.id,
            store.name,
            store.description,
            store.active,
            store.imageKey,
            store.vendorId,
            store.addressId,
            store.phoneNumber,
            store.type,
            store.version));
  }
}
