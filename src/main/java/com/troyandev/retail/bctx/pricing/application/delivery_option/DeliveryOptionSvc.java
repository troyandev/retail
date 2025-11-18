package com.troyandev.retail.bctx.pricing.application.delivery_option;

import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.pricing.application.composite.DeleteDeliveryOptionRequest;
import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.CreateDeliveryOptionComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.DeliveryOptionProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.UpdateDeliveryOptionComposite;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.DeliveryOption;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.DeliveryOptionFactory;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.DeliveryOptionRepository;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.core.buildingblock.application.ApplicationService;

@Service
public class DeliveryOptionSvc implements ApplicationService {

  private DeliveryOptionRepository deliveryOptionRepository;
  private DeliveryOptionFactory deliveryOptionFactory;

  DeliveryOptionSvc(
      DeliveryOptionRepository deliveryOptionRepository,
      DeliveryOptionFactory deliveryOptionFactory) {
    this.deliveryOptionRepository = deliveryOptionRepository;
    this.deliveryOptionFactory = deliveryOptionFactory;
  }

  public DeliveryOptionId createDeliveryOption(CreateDeliveryOptionComposite request) {
    DeliveryOption deliveryOption = deliveryOptionFactory.create(request);
    deliveryOptionRepository.save(deliveryOption);
    return deliveryOption.getId();
  }

  public DeliveryOptionId updateDeliveryOption(UpdateDeliveryOptionComposite request) {
    DeliveryOption deliveryOption =
        deliveryOptionRepository.findById(request.id(), request.version());
    deliveryOption.updateFields(request);
    return deliveryOption.getId();
  }

  public void deleteDeliveryOption(DeleteDeliveryOptionRequest request) {
    DeliveryOption deliveryOption =
        deliveryOptionRepository.findById(request.id(), request.version());
    deliveryOptionRepository.delete(deliveryOption);
  }

  public DeliveryOptionProjection getDeliveryOption(DeliveryOptionId id) {
    return deliveryOptionRepository.getDeliveryOption(id);
  }
}
