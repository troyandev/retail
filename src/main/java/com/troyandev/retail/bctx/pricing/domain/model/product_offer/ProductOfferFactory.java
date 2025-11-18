package com.troyandev.retail.bctx.pricing.domain.model.product_offer;

import org.springframework.stereotype.Component;

import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.CreateProductOfferComposite;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductName;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferReadOnly;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.ProductUnit;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.ProductUnitRepository;
import com.troyandev.retail.bctx.pricing.domain.model.store.Store;
import com.troyandev.retail.bctx.pricing.domain.model.store.StoreRepository;
import com.troyandev.retail.bctx.pricing.domain.service.ProductExtDomainService;
import com.troyandev.retail.bctx.product.domain.composite.ProductFullProjection;
import com.troyandev.retail.core.buildingblock.domain.entity.DomainFactory;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Component
public class ProductOfferFactory implements DomainFactory {

  private final ProductUnitRepository productUnitRepository;
  private final StoreRepository storeRepository;
  private final ProductExtDomainService productExtDomainService;

  ProductOfferFactory(
      ProductUnitRepository productUnitRepository,
      StoreRepository storeRepository,
      ProductExtDomainService productExtDomainService) {
    this.productUnitRepository = productUnitRepository;
    this.storeRepository = storeRepository;
    this.productExtDomainService = productExtDomainService;
  }

  public ProductOffer create(CreateProductOfferComposite request) {
    ProductUnit productUnit = productUnitRepository.findById(request.unitId());
    Store store = storeRepository.findById(request.storeId());

    ProductFullProjection product = productExtDomainService.findById(request.productId());

    ImageKey imageKey = request.imageKey();

    if (request.imageKey() == null) {
      imageKey = product.imageKey();
    }

    return new ProductOffer(
        request.productId(),
        ProductOfferProductName.from(product.name()),
        ProductOfferProductDescription.from(product.description()),
        store,
        request.productOfferDescription(),
        request.price(),
        request.isActive(),
        imageKey,
        productUnit,
        ProductOfferReadOnly.FALSE);
  }
}
