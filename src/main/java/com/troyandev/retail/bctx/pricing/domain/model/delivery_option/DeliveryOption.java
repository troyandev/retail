package com.troyandev.retail.bctx.pricing.domain.model.delivery_option;

import static java.util.Objects.requireNonNull;
import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import jakarta.annotation.Nullable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.troyandev.retail.bctx.pricing.domain.composite.delivery_option.UpdateDeliveryOptionComposite;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionDescription;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionName;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionPrice;
import com.troyandev.retail.core.buildingblock.domain.entity.AuditDomainEntity;

@Entity
@Table(name = "delivery_option", schema = "pricing")
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class DeliveryOption extends AuditDomainEntity {

  @EmbeddedId private DeliveryOptionId id;

  private DeliveryOptionName name;

  private DeliveryOptionPrice price;

  @Nullable private DeliveryOptionDescription description;

  DeliveryOption(
      DeliveryOptionName name, DeliveryOptionDescription description, DeliveryOptionPrice price) {
    this.name = requireNonNull(name);
    this.price = requireNonNull(price);
    this.description = description;
  }

  public void updateFields(UpdateDeliveryOptionComposite request) {
    this.name = request.name();
    this.price = request.price();
    this.description = request.description();
  }
}
