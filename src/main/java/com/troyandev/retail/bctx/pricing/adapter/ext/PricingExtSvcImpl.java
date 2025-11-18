package com.troyandev.retail.bctx.pricing.adapter.ext;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.basic.adapter.address.AddressController;
import com.troyandev.retail.bctx.basic.domain.composite.AddressCreationComposite;
import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.pricing.application.ext.BasicExtSvc;
import com.troyandev.retail.bctx.pricing.application.ext.VendorExtSvc;
import com.troyandev.retail.bctx.pricing.domain.model.product_offer.attr.ProductOfferProductId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreAddressId;
import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.bctx.pricing.domain.service.ProductExtDomainService;
import com.troyandev.retail.bctx.product.adapter.InternalProductController;
import com.troyandev.retail.bctx.product.domain.composite.ProductFullProjection;
import com.troyandev.retail.bctx.product.domain.model.product.attr.ProductId;
import com.troyandev.retail.bctx.vendor.adapter.vendor.VendorController;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorCreationComposite;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorProjection;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;

@Service
public class PricingExtSvcImpl implements BasicExtSvc, VendorExtSvc, ProductExtDomainService {

  private final AddressController addressController;
  private final VendorController vendorController;
  private final InternalProductController productInternalController;

  PricingExtSvcImpl(
      AddressController addressController,
      VendorController vendorController,
      InternalProductController productInternalController) {
    this.addressController = addressController;
    this.vendorController = vendorController;
    this.productInternalController = productInternalController;
  }

  @Override
  public StoreAddressId addAddress(AddressCreationComposite addressCreationComposite) {
    return StoreAddressId.fromAddresId(addressController.addAddress(addressCreationComposite));
  }

  @Override
  public List<AddressProjection> findAllById(Set<AddressId> addressIds) {
    return addressController.findAllById(addressIds);
  }

  @Override
  public StoreVendorId addVendor(VendorCreationComposite vendorCreationComposite) {
    return StoreVendorId.fromVendorId(vendorController.addVendor(vendorCreationComposite));
  }

  @Override
  public List<VendorProjection> list(List<StoreVendorId> vendorIds) {
    return vendorController.list(vendorIds.stream().map(StoreVendorId::toVendorId).toList());
  }

  @Override
  public VendorProjection findById(StoreVendorId vendorId) {
    return vendorController.findById(vendorId.toVendorId());
  }
  
  @Override
  public ProductFullProjection findById(ProductOfferProductId id) {
    return productInternalController.findById(new ProductId(id.value()));
  }

  @Override
  public StoreVendorId getVendorIdByEmail(VendorEmail email) {
    return StoreVendorId.fromVendorId(vendorController.getVendorIdByEmail(email));
  }

  @Override
  public AddressProjection findAdress(StoreAddressId addressId) {
    return addressController.getAddress(addressId.toAddressId());
  }
}
