package com.troyandev.retail.bctx.pricing.adapter;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;

import com.troyandev.retail.bctx.pricing.application.store.StoreAppSvc;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreDeliveryOptionProjection;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@RequestMapping("/pricing/public")
public class PublicPricingController implements ApiController {

  private final StoreAppSvc storeService;

  PublicPricingController(StoreAppSvc storeService) {
    this.storeService = storeService;
  }

  @GetMapping("/delivery-options/{storeId}")
  @Operation(summary = "public")
  public List<StoreDeliveryOptionProjection> getStoreDeliveryOptions(
      @NotNull @Valid @PathVariable StoreId storeId) {
    return storeService.getStoreDeliveryOptions(storeId);
  }
}
