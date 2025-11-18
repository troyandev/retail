package com.troyandev.retail.bctx.ad.application.ext;

import com.troyandev.retail.bctx.ad.domain.model.post.attr.PostStoreId;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreProjection;
import com.troyandev.retail.core.buildingblock.application.ApplicationExternalService;

public interface StoreExtSvc extends ApplicationExternalService {

  StoreProjection findById(PostStoreId storeId);

  boolean isStoreExist(PostStoreId storeId);
}
