package com.troyandev.retail.bctx.ad.adapter.ext;

import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.ad.application.ext.StoreExtSvc;
import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStoreId;
import com.troyandev.retail.bctx.pricing.adapter.store.StoreController;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreProjection;

@Service
public class AdExtSvcImpl implements StoreExtSvc {

  private final StoreController storeController;

  AdExtSvcImpl(StoreController storeController) {
    this.storeController = storeController;
  }

  @Override
  public StoreProjection findById(PostStoreId storeId) {
    return storeController.findById(storeId.toStoreId());
  }

  @Override
  public boolean isStoreExist(PostStoreId storeId) {
    return storeController.isStoreExist(storeId.toStoreId());
  }
}
