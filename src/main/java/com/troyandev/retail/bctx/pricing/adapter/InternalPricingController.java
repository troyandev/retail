package com.troyandev.retail.bctx.pricing.adapter;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Hidden;

import com.troyandev.retail.bctx.pricing.application.product_offer.ProductOfferAppSvc;
import com.troyandev.retail.bctx.pricing.application.product_offer.SetProductOffersReadOnlyRequest;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferForOrderComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferForOrderProjection;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@Hidden
@RequestMapping("/product-offers")
public class InternalPricingController implements ApiController {

  private final ProductOfferAppSvc productOfferService;

  InternalPricingController(ProductOfferAppSvc productOfferService) {
    this.productOfferService = productOfferService;
  }

  @Hidden
  public ProductOfferForOrderProjection getProductOfferVendorIds(
      @Valid ProductOfferId productOfferIds) {
    return productOfferService.listProductOffersWithVendors(productOfferIds);
  }

  @Hidden
  public ProductOfferForOrderComposite getProductOfferForOrder(
      @Valid ProductOfferId productOfferId) {
    return productOfferService.getProductOfferForOrder(productOfferId);
  }

  @Hidden
  @PostMapping("/set-read-only")
  @Transactional
  public void setReadOnly(@RequestBody @Valid SetProductOffersReadOnlyRequest request) {
    productOfferService.setProductOfferAsReadOnly(request);
  }
}
