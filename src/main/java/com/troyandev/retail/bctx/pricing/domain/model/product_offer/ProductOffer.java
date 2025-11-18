package com.troyandev.retail.bctx.pricing.domain.model.product_offer;

import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import jakarta.annotation.Nullable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.ValidationException;

import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.UpdateProductOfferComposite;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferActive;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferPrice;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductName;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferReadOnly;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.ProductUnit;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.ProductUnitRepository;
import com.troyandev.retail.bctx.pricing.domain.model.store.Store;
import com.troyandev.retail.core.buildingblock.domain.entity.AuditDomainEntity;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@Entity
@Table(name = "PRODUCT_OFFER", schema = "PRICING")
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class ProductOffer extends AuditDomainEntity {

  @EmbeddedId private ProductOfferId id;

  private ProductOfferProductId productId;

  private ProductOfferProductName productName;

  private ProductOfferProductDescription productDescription;

  @ManyToOne
  @JoinColumn(name = "store_id", referencedColumnName = "id")
  private Store store;

  @Nullable private ProductOfferDescription description;

  private ProductOfferPrice price;

  private ProductOfferActive active;

  private ImageKey imageKey;

  private ProductOfferReadOnly readOnly;

  @OneToOne
  @JoinColumn(name = "product_unit_id", referencedColumnName = "id")
  private ProductUnit productUnit;

  ProductOffer(
      ProductOfferProductId productId,
      ProductOfferProductName productName,
      ProductOfferProductDescription productDescription,
      Store store,
      ProductOfferDescription description,
      ProductOfferPrice price,
      ProductOfferActive active,
      ImageKey imageKey,
      ProductUnit productUnit,
      ProductOfferReadOnly readOnly) {
    this.productId = productId;
    this.productName = productName;
    this.productDescription = productDescription;
    this.store = store;
    this.description = description;
    this.price = price;
    this.active = active;
    this.imageKey = imageKey;
    this.productUnit = productUnit;
    this.readOnly = readOnly;
  }

  public boolean isReadOnly() {
    return ProductOfferReadOnly.TRUE.equals(readOnly);
  }

  public void setReadOnly() {
    this.readOnly = ProductOfferReadOnly.TRUE;
  }

  /** Once product offer is active it can't be edit. */
  public void activate() {
    this.active = ProductOfferActive.TRUE;
    setReadOnly();
  }

  public void deactivate() {
    this.active = ProductOfferActive.FALSE;
  }

  public boolean isActive() {
    return ProductOfferActive.TRUE.equals(active);
  }

  public void updateFields(UpdateProductOfferComposite request, ProductUnitRepository repository) {

    validate();

    if (!this.productUnit.getId().equals(request.unitId())) {
      this.productUnit = repository.findById(request.unitId());
    }

    this.productId = request.productId();
    this.description = request.productOfferDescription();
    this.price = request.price();
    this.imageKey = request.imageKey();
  }

  /**
   * Product offer could be readonly in case if some orders already use id (in progress or
   * completed).
   *
   * <p>In case if product offer is active - it is shown to the users, for update - it should be
   * deactivated first (to prevent ordering)
   */
  private void validate() {
    if (isActive()) {
      throw new ValidationException("Product offer can't be updated in active state");
    }

    if (isReadOnly()) {
      throw new ValidationException("Product offer can't be updated as it is read-only");
    }
  }
}
