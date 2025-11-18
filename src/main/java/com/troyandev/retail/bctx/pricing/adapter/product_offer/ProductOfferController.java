package com.troyandev.retail.bctx.pricing.adapter.product_offer;

import java.util.List;

import jakarta.annotation.Nullable;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;

import com.troyandev.retail.bctx.pricing.application.composite.ProductOfferComposite;
import com.troyandev.retail.bctx.pricing.application.product_offer.ProductOfferAppSvc;
import com.troyandev.retail.bctx.pricing.application.product_offer.ProductOfferIdWithVersionRequest;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.CreateProductOfferComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.UpdateProductOfferComposite;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferActive;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@RequestMapping("/product-offers")
public class ProductOfferController implements ApiController {

  private final ProductOfferAppSvc productOfferService;

  ProductOfferController(ProductOfferAppSvc productOfferService) {
    this.productOfferService = productOfferService;
  }

  @PostMapping
  @Transactional
  public ProductOfferId addProductOffer(@RequestBody @Valid CreateProductOfferComposite request) {
    return productOfferService.createProductOffer(request);
  }

  @PostMapping("/update")
  @Transactional
  public ProductOfferId updateProductOffer(
      @RequestBody @Valid UpdateProductOfferComposite request) {
    return productOfferService.updateProductOffer(request);
  }

  @PostMapping("/activate")
  @Transactional
  public ProductOfferId activateProductOffer(
      @RequestBody @Valid ProductOfferIdWithVersionRequest request) {
    return productOfferService.activateProductOffer(request);
  }

  @PostMapping("/deactivate")
  @Transactional
  public ProductOfferId deactivateProductOffer(
      @RequestBody @Valid ProductOfferIdWithVersionRequest request) {
    return productOfferService.deactivateProductOffer(request);
  }

  @GetMapping
  @Operation(summary = "public")
  public List<ProductOfferComposite> getProductOffersByStoreId(
      @RequestParam("store_id") @Nullable @Valid StoreId storeId,
      @RequestParam(value = "active_only", defaultValue = "true") @Valid
          ProductOfferActive active) {
    if (storeId != null) {
      return productOfferService.getProductOfferForCustomer(storeId, active);
    } else {
      return productOfferService.getAllProductOfferForCustomer(active);
    }
  }

  @GetMapping("/by-product")
  @Operation(summary = "public")
  public List<ProductOfferComposite> getProductOffersByProductId(
      @RequestParam("product_id") @Valid ProductOfferProductId productId) {
    return productOfferService.getProductOfferByProduct(productId);
  }

  @GetMapping("/{id}")
  @Operation(summary = "public")
  public ProductOfferComposite getProductOfferDetails(@PathVariable @Valid ProductOfferId id) {
    return productOfferService.getProductOfferForCustomer(id);
  }
}
