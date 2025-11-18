package com.troyandev.retail.bctx.vendor.domain.model.vendor;

import static com.troyandev.retail.bctx.vendor.domain.model.vendor.QVendor.vendor;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.troyandev.retail.bctx.vendor.domain.composite.QVendorProjection;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorProjection;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;

@Repository
public class VendorRepository extends AbstractDomainRepository<Vendor, VendorId> {

  VendorRepository() {
    super(vendor, vendor.id);
  }

  public List<VendorProjection> findAllById(List<VendorId> vendorIds) {
    return select(
            new QVendorProjection(
                vendor.id, 
                vendor.name, 
                vendor.phoneNumber, 
                vendor.email, 
                vendor.version))
        .where(vendor.id.in(vendorIds))
        .fetch();
  }

  public VendorProjection findVendorCompositeById(VendorId vendorId) {
    return checkExistent(
        select(
                new QVendorProjection(
                    vendor.id, 
                    vendor.name, 
                    vendor.phoneNumber, 
                    vendor.email, 
                    vendor.version))
            .where(vendor.id.eq(vendorId))
            .fetchOne(),
        vendorId);
  }

  public Optional<VendorProjection> getVendorCompositeById(VendorEmail vendorEmail) {
    return Optional.ofNullable(
        select(
                new QVendorProjection(
                    vendor.id, 
                    vendor.name, 
                    vendor.phoneNumber, 
                    vendor.email, 
                    vendor.version))
            .where(vendor.email.eq(vendorEmail))
            .fetchOne());
  }

  public VendorId getVendorIdByEmail(VendorEmail email) {
    return checkExistent(select(vendor.id).where(vendor.email.eq(email)).fetchOne(), email);
  }

  public boolean exists(VendorEmail vendorEmail) {
    return select(vendor.id).where(vendor.email.eq(vendorEmail)).fetchOne() != null;
  }
}
