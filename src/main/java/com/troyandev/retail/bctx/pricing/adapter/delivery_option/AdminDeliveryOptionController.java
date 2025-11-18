package com.troyandev.retail.bctx.pricing.adapter.delivery_option;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.troyandev.retail.bctx.pricing.application.composite.DeleteDeliveryOptionRequest;
import com.troyandev.retail.bctx.pricing.application.delivery_option.DeliveryOptionSvc;
import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.CreateDeliveryOptionComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.UpdateDeliveryOptionComposite;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@RequestMapping("/pricing/admin/delivery-options")
public class AdminDeliveryOptionController implements ApiController {

  private DeliveryOptionSvc deliveryOptionService;

  AdminDeliveryOptionController(DeliveryOptionSvc deliveryOptionService) {
    this.deliveryOptionService = deliveryOptionService;
  }

  @PostMapping
  @Transactional
  public DeliveryOptionId addDeliveryOption(
      @RequestBody @Valid CreateDeliveryOptionComposite request) {
    return deliveryOptionService.createDeliveryOption(request);
  }

  @PostMapping("/update")
  @Transactional
  public DeliveryOptionId updateDeliveryOption(
      @RequestBody @Valid UpdateDeliveryOptionComposite request) {
    return deliveryOptionService.updateDeliveryOption(request);
  }

  @PostMapping("/delete")
  @Transactional
  public void deleteDeliveryOption(@RequestBody @Valid DeleteDeliveryOptionRequest request) {
    deliveryOptionService.deleteDeliveryOption(request);
  }
}
