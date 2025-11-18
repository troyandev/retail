package com.troyandev.retail.bctx.pricing.adapter.delivery_option;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;

import com.troyandev.retail.bctx.pricing.application.delivery_option.DeliveryOptionSvc;
import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.DeliveryOptionProjection;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@RequestMapping("/pricing/delivery-options")
public class DeliveryOptionController implements ApiController {

  private final DeliveryOptionSvc deliveryOptionService;

  DeliveryOptionController(DeliveryOptionSvc deliveryOptionService) {
    this.deliveryOptionService = deliveryOptionService;
  }

  @GetMapping("/{id}")
  @Operation(hidden = true)
  public DeliveryOptionProjection getDeliveryOptionById(
      @PathVariable @Valid @NotNull DeliveryOptionId id) {
    return deliveryOptionService.getDeliveryOption(id);
  }
}
