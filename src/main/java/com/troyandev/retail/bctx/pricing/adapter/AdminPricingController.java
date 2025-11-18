package com.troyandev.retail.bctx.pricing.adapter;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.troyandev.retail.bctx.pricing.application.store.AttachDeliveryOptionToStoreRequest;
import com.troyandev.retail.bctx.pricing.application.store.DetachDeliveryOptionFromStoreRequest;
import com.troyandev.retail.bctx.pricing.application.store.StoreAppSvc;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@RequestMapping("/pricing/admin")
public class AdminPricingController implements ApiController {

  private StoreAppSvc storeService;

  AdminPricingController(StoreAppSvc storeService) {
    this.storeService = storeService;
  }

  @PostMapping("/stores/{storeId}/attach-delivery-option")
  @Transactional
  public void addDeliveryOption(
      @Valid @NotNull @PathVariable StoreId storeId,
      @Valid @NotNull @RequestBody AttachDeliveryOptionToStoreRequest request) {
    storeService.attachDeliveryOption(storeId, request);
  }

  @PostMapping("/stores/{storeId}/detach-delivery-option")
  @Transactional
  public void removeDeliveryOption(
      @Valid @NotNull @PathVariable StoreId storeId,
      @Valid @NotNull @RequestBody DetachDeliveryOptionFromStoreRequest request) {
    storeService.detachDeliveryOption(storeId, request);
  }
}
