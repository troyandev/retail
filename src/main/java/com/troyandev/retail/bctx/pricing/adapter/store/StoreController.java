package com.troyandev.retail.bctx.pricing.adapter.store;

import java.util.List;

import jakarta.annotation.Nullable;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;

import com.troyandev.retail.bctx.pricing.application.store.StoreAdressCreationRequest;
import com.troyandev.retail.bctx.pricing.application.store.StoreAdressVendorCreationRequest;
import com.troyandev.retail.bctx.pricing.application.store.StoreAppComposite;
import com.troyandev.retail.bctx.pricing.application.store.StoreAppSvc;
import com.troyandev.retail.bctx.pricing.application.store.StoreUpdateRequest;
import com.troyandev.retail.bctx.pricing.domain.composite.store.StoreProjection;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@RequestMapping("/stores")
public class StoreController implements ApiController {

  private final StoreAppSvc storeService;

  StoreController(StoreAppSvc storeService) {
    this.storeService = storeService;
  }

  @GetMapping
  @Operation(summary = "public")
  public List<StoreAppComposite> listAll(
      @RequestParam("vendor-id") @Valid @Nullable StoreVendorId vendorId) {
    if (vendorId != null) {
      return storeService.getStores(vendorId);
    } else {
      return storeService.getAllStores();
    }
  }

  @GetMapping("/{id}")
  @Operation(summary = "public")
  public StoreAppComposite getStore(@Valid @NotNull @PathVariable("id") StoreId storeId) {
    return storeService.getStore(storeId);
  }

  @PostMapping
  @Transactional
  public StoreId createStore(
      @Valid @NotNull @RequestBody StoreAdressVendorCreationRequest storeCreationComposite) {
    return storeService.createStore(storeCreationComposite);
  }

  @PostMapping("/{id}")
  @Transactional
  public StoreId updateStore(
      @Valid @NotNull @PathVariable("id") StoreId storeId,
      @Valid @NotNull @RequestBody StoreUpdateRequest storeUpdateRequest) {
    return storeService.updateStore(storeId, storeUpdateRequest);
  }

  @PostMapping("/with-vendor-id")
  @Transactional
  public StoreId createStoreWithVendorId(
      @Valid @NotNull @RequestBody StoreAdressCreationRequest storeCreationComposite) {
    return storeService.createStore(storeCreationComposite);
  }

  @Hidden
  public StoreProjection findById(@Valid @NotNull StoreId storeId) {
    return storeService.findStoreById(storeId);
  }

  @Hidden
  public boolean isStoreExist(@Valid @NotNull StoreId storeId) {
    return storeService.isStoreExist(storeId);
  }

  public List<StoreAppComposite> listByIds(@Valid @NotNull List<StoreId> ids) {
    return storeService.getStoreDetails(ids);
  }
}
