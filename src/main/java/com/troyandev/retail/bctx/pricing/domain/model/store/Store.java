package com.troyandev.retail.bctx.pricing.domain.model.store;

import static jakarta.persistence.EnumType.STRING;
import static jakarta.persistence.FetchType.EAGER;
import static java.util.Objects.requireNonNull;
import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.DeliveryOption;
import com.troyandev.retail.bctx.pricing.domain.model.delivery_option.attr.DeliveryOptionId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreActive;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreAddressId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreDescription;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreName;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StorePhoneNumber;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreType;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.core.buildingblock.domain.entity.AuditDomainEntity;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Entity
@Table(name = "store", schema = "pricing")
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class Store extends AuditDomainEntity {

  @EmbeddedId private StoreId id;

  private StoreName name;

  private StoreDescription description;

  private StoreActive active;

  private StoreVendorId vendorId;

  private StoreAddressId addressId;

  private StorePhoneNumber phoneNumber;

  @Enumerated(STRING)
  @Column(name = "type")
  private StoreType type;

  @ManyToMany(fetch = EAGER)
  @JoinTable(
      name = "store_delivery_option",
      schema = "pricing",
      joinColumns = @JoinColumn(name = "store_id", referencedColumnName = "id"),
      inverseJoinColumns = @JoinColumn(name = "delivery_option_id", referencedColumnName = "id"))
  @Builder.Default
  private Set<DeliveryOption> deliveryOptions = new HashSet<>();

  @Nullable private ImageKey imageKey;

  Store(
      StoreName name,
      StoreDescription description,
      StoreActive active,
      StoreVendorId vendorId,
      StoreAddressId addressId,
      ImageKey imageKey,
      StorePhoneNumber phoneNumber,
      StoreType type) {
    this.name = requireNonNull(name);
    this.description = requireNonNull(description);
    this.active = requireNonNull(active);
    this.vendorId = requireNonNull(vendorId);
    this.addressId = requireNonNull(addressId);
    this.phoneNumber = requireNonNull(phoneNumber);
    this.imageKey = imageKey;
    this.type = requireNonNull(type);
  }

  public void attachDeliveryOption(DeliveryOption deliveryOption) {
    deliveryOptions.add(deliveryOption);
  }

  public boolean detachDeliveryOption(DeliveryOptionId deliveryOptionId) {
    return deliveryOptions.removeIf(d -> d.getId().equals(deliveryOptionId));
  }

  public void update(
      StoreName name,
      StoreDescription description,
      StorePhoneNumber phoneNumber,
      ImageKey imageKey,
      StoreActive active,
      StoreType type) {
    this.name = requireNonNull(name);
    this.description = requireNonNull(description);
    this.phoneNumber = requireNonNull(phoneNumber);
    this.active = requireNonNull(active);
    this.imageKey = imageKey;
    this.type = requireNonNull(type);
  }
}
