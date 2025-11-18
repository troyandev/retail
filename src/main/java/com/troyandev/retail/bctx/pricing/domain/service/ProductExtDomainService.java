package com.troyandev.retail.bctx.pricing.domain.service;

import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.bctx.product.domain.composite.ProductFullProjection;
import com.troyandev.retail.core.buildingblock.domain.DomainExternalService;

public interface ProductExtDomainService extends DomainExternalService {

  ProductFullProjection findById(ProductOfferProductId id);
}
