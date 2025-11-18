package com.troyandev.retail.bctx.pricing.application.ext;

import java.util.List;

import com.troyandev.retail.bctx.pricing.domain.model.store.attr.StoreVendorId;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorCreationComposite;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorProjection;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.core.buildingblock.application.ApplicationExternalService;

public interface VendorExtSvc extends ApplicationExternalService {

  public StoreVendorId addVendor(VendorCreationComposite vendorCreationComposite);

  public List<VendorProjection> list(List<StoreVendorId> vendorIds);

  public VendorProjection findById(StoreVendorId vendorId);

  public StoreVendorId getVendorIdByEmail(VendorEmail email);
}
