package com.troyandev.retail.bctx.pricing.domain.model.product_offer;

import static com.troyandev.retail.bctx.pricing.domain.model.product_offer.QProductOffer.productOffer;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.querydsl.jpa.JPQLQuery;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferForOrderComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferForOrderProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.QProductOfferForOrderComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.QProductOfferForOrderProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.QProductOfferProjection;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferActive;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;

@Repository
public class ProductOfferRepository extends AbstractDomainRepository<ProductOffer, ProductOfferId> {

  ProductOfferRepository() {
    super(productOffer, productOffer.id);
  }

  public List<ProductOfferProjection> listAllActiveProductOffers(ProductOfferActive active) {
    JPQLQuery<ProductOfferProjection> selectProductOfferQuery =
        select(createProductOfferComposite());

    if (active == null || ProductOfferActive.TRUE.equals(active)) {
      selectProductOfferQuery = selectProductOfferQuery.where(productOffer.active.value.isTrue());
    }

    return selectProductOfferQuery.fetch();
  }

  public List<ProductOfferProjection> listActiveProductOffersByStoreId(
      StoreId storeId, ProductOfferActive active) {

    JPQLQuery<ProductOfferProjection> selectProductOfferQuery =
        select(createProductOfferComposite()).where(productOffer.store.id.eq(storeId));

    if (active == null || ProductOfferActive.TRUE.equals(active)) {
      selectProductOfferQuery = selectProductOfferQuery.where(productOffer.active.value.isTrue());
    }

    return selectProductOfferQuery.fetch();
  }

  public ProductOfferProjection findProductOfferDetailsById(ProductOfferId productOfferId) {
    return checkExistent(
        select(createProductOfferComposite()).where(productOffer.id.eq(productOfferId)).fetchOne(),
        productOfferId);
  }

  private static QProductOfferProjection createProductOfferComposite() {
    return new QProductOfferProjection(
        productOffer.id,
        productOffer.description,
        productOffer.price,
        productOffer.productId,
        productOffer.productName,
        productOffer.productDescription,
        productOffer.imageKey,
        productOffer.store.id,
        productOffer.store.name,
        productOffer.store.vendorId,
        productOffer.productUnit.id,
        productOffer.productUnit.name,
        productOffer.productUnit.description,
        productOffer.active,
        productOffer.version,
        productOffer.readOnly);
  }

  public List<ProductOfferId> listProductOfferIdsByVendorId(StoreVendorId stallVendorId) {
    return select(productOffer.id).where(productOffer.store.vendorId.eq(stallVendorId)).fetch();
  }

  public ProductOfferForOrderProjection listProductOfferIdsByProductOffersIds(
      ProductOfferId productOfferId) {
    return checkExistent(
        select(
                new QProductOfferForOrderProjection(
                    productOffer.id,
                    productOffer.productId,
                    productOffer.productName,
                    productOffer.productDescription,
                    productOffer.description,
                    productOffer.productUnit.name,
                    productOffer.productUnit.description,
                    productOffer.price))
            .where(productOffer.id.eq(productOfferId))
            .fetchOne(),
        productOfferId);
  }

  /** Product offer should not be deleted because Orders depends on it. */
  @Override
  public void delete(ProductOffer productOffer) {
    productOffer.deactivate();
  }

  public ProductOfferForOrderComposite getProductOfferWithUnitComposite(
      ProductOfferId productOfferId) {
    return checkExistent(
        select(
                new QProductOfferForOrderComposite(
                    productOffer.description,
                    productOffer.price,
                    productOffer.productUnit.name,
                    productOffer.productUnit.description,
                    productOffer.productId,
                    productOffer.productName,
                    productOffer.productDescription))
            .where(productOffer.id.eq(productOfferId))
            .fetchOne(),
        productOfferId);
  }

  public List<ProductOfferProjection> listActiveProductOfferByProduct(
      ProductOfferProductId productId) {
    return select(createProductOfferComposite())
        .where(productOffer.productId.eq(productId).and(productOffer.active.value.isTrue()))
        .fetch();
  }
}
