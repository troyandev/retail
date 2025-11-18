package com.troyandev.retail.bctx.pricing.application.product_offer;

import java.util.List;
import java.util.Optional;

import jakarta.validation.Valid;

import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.pricing.application.composite.ProductOfferComposite;
import com.troyandev.retail.bctx.pricing.application.ext.VendorExtSvc;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.CreateProductOfferComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferForOrderComposite;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferForOrderProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.ProductOfferProjection;
import com.troyandev.retail.bctx.pricing.domain.composite.product_offer.UpdateProductOfferComposite;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.ProductOffer;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.ProductOfferFactory;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.ProductOfferRepository;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferActive;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferId;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.ProductUnitRepository;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorProjection;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.core.application.image.ImageExtSvc;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.buildingblock.application.ApplicationService;

@Service
public class ProductOfferAppSvc implements ApplicationService {

  private final ProductOfferRepository productOfferRepository;
  private final ProductUnitRepository productUnitRepository;
  private final VendorExtSvc vendorExtSvc;
  private final ProductOfferMapper productOfferMapper;
  private final ProductOfferFactory productOfferFactory;

  private final ImageExtSvc imageService;

  ProductOfferAppSvc(
      ProductOfferRepository productOfferRepository,
      ProductUnitRepository productUnitRepository,
      VendorExtSvc vendorExtSvc,
      ProductOfferMapper productOfferMapper,
      ProductOfferFactory productOfferFactory,
      ImageExtSvc imageService) {
    this.productOfferRepository = productOfferRepository;
    this.productUnitRepository = productUnitRepository;
    this.vendorExtSvc = vendorExtSvc;
    this.productOfferMapper = productOfferMapper;
    this.productOfferFactory = productOfferFactory;
    this.imageService = imageService;
  }

  public List<ProductOfferComposite> getAllProductOfferForCustomer(ProductOfferActive active) {
    List<ProductOfferProjection> productOffers =
        productOfferRepository.listAllActiveProductOffers(active);
    return enrichProductOffers(productOffers);
  }

  public List<ProductOfferComposite> getProductOfferByProduct(ProductOfferProductId productId) {
    List<ProductOfferProjection> productOffers =
        productOfferRepository.listActiveProductOfferByProduct(productId);
    return enrichProductOffers(productOffers);
  }

  private List<ProductOfferComposite> enrichProductOffers(
      List<ProductOfferProjection> productOffers) {

    List<VendorProjection> vendors = getVendors(productOffers);

    return productOffers.stream()
        .map(productOffer -> mapToProductOfferAppComposite(productOffer, vendors))
        .toList();
  }

  public ProductOfferId updateProductOffer(UpdateProductOfferComposite request) {
    ProductOffer productOffer = productOfferRepository.findById(request.id(), request.version());

    productOffer.updateFields(request, productUnitRepository);

    return productOffer.getId();
  }

  public ProductOfferId activateProductOffer(ProductOfferIdWithVersionRequest request) {
    ProductOffer productOffer = productOfferRepository.findById(request.id(), request.version());
    productOffer.activate();
    return productOffer.getId();
  }

  public ProductOfferId deactivateProductOffer(ProductOfferIdWithVersionRequest request) {
    ProductOffer productOffer = productOfferRepository.findById(request.id(), request.version());
    productOffer.deactivate();
    return productOffer.getId();
  }

  /** Product offers that take part in orders should be readonly. */
  public void setProductOfferAsReadOnly(SetProductOffersReadOnlyRequest request) {
    for (ProductOfferId productOfferId : request.productOfferIds()) {
      ProductOffer productOffer =
          productOfferRepository.findByIdIgnoringOptimistingLocking(productOfferId);
      productOffer.setReadOnly();
    }
  }

  public ProductOfferId createProductOffer(CreateProductOfferComposite request) {
    ProductOffer productOffer = productOfferFactory.create(request);
    productOfferRepository.save(productOffer);
    return productOffer.getId();
  }

  public List<ProductOfferComposite> getProductOfferForCustomer(
      StoreId storeId, @Valid ProductOfferActive active) {
    List<ProductOfferProjection> productOffers =
        productOfferRepository.listActiveProductOffersByStoreId(storeId, active);
    return enrichProductOffers(productOffers);
  }

  public ProductOfferComposite getProductOfferForCustomer(ProductOfferId productOfferId) {
    ProductOfferProjection productOffer =
        productOfferRepository.findProductOfferDetailsById(productOfferId);
    VendorProjection vendor = vendorExtSvc.findById(productOffer.vendorId());
    Optional<ImageUrl> imageUrl = imageService.getImageUrl(productOffer.imageKey());

    return productOfferMapper.toProductOfferAppComposite(
        productOffer, vendor, imageUrl.orElse(null));
  }

  private ProductOfferComposite mapToProductOfferAppComposite(
      ProductOfferProjection productOffer, List<VendorProjection> vendors) {
    VendorProjection vendor =
        getVendorById(productOffer.vendorId().toVendorId(), vendors).orElseThrow();
    Optional<ImageUrl> imageUrl = imageService.getImageUrl(productOffer.imageKey());

    return productOfferMapper.toProductOfferAppComposite(
        productOffer, vendor, imageUrl.orElse(null));
  }

  private List<VendorProjection> getVendors(List<ProductOfferProjection> productOffers) {
    List<StoreVendorId> vendorIds =
        productOffers.stream().map(ProductOfferProjection::vendorId).toList();
    return vendorExtSvc.list(vendorIds);
  }

  private Optional<VendorProjection> getVendorById(
      VendorId vendorId, List<VendorProjection> vendors) {
    return vendors.stream().filter(vendor -> vendor.id().equals(vendorId)).findFirst();
  }

  public ProductOfferForOrderProjection listProductOffersWithVendors(
      ProductOfferId productOfferId) {
    return productOfferRepository.listProductOfferIdsByProductOffersIds(productOfferId);
  }

  public ProductOfferForOrderComposite getProductOfferForOrder(ProductOfferId productOfferId) {
    return productOfferRepository.getProductOfferWithUnitComposite(productOfferId);
  }
}
