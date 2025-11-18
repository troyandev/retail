package com.troyandev.retail.bctx.vendor.application.vendor;

import java.util.List;
import java.util.Optional;

import jakarta.validation.ValidationException;

import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.customer.application.ext.UserExtSvc;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorCreationComposite;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorProjection;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.Vendor;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.VendorFactory;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.VendorRepository;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.core.application.user.UserUpdateRequest;
import com.troyandev.retail.core.buildingblock.application.ApplicationService;
import com.troyandev.retail.core.domain.composite.UserInfoProjection;

@Service
public class VendorAppSvc implements ApplicationService {

  private final VendorFactory vendorFactory;
  private final VendorRepository vendorRepository;
  private final UserExtSvc userExtSvc;

  VendorAppSvc(
      VendorFactory vendorFactory, VendorRepository vendorRepository, UserExtSvc userExtSvc) {
    this.vendorFactory = vendorFactory;
    this.vendorRepository = vendorRepository;
    this.userExtSvc = userExtSvc;
  }

  public VendorId createVendor(VendorCreationComposite vendorCreationComposite) {

    checkIfVendorEmailNotExists(vendorCreationComposite);

    Vendor vendor = vendorFactory.create(vendorCreationComposite);
    vendorRepository.save(vendor);
    return vendor.getId();
  }

  private void checkIfVendorEmailNotExists(VendorCreationComposite vendorCreationComposite) {
    if (vendorRepository.exists(vendorCreationComposite.email())) {
      throw new ValidationException(
          "Vendor with email " + vendorCreationComposite.email().value() + " already exists");
    }
  }

  public List<VendorProjection> list(List<VendorId> vendorIds) {
    return vendorRepository.findAllById(vendorIds);
  }

  public VendorProjection findById(VendorId vendorIds) {
    return vendorRepository.findVendorCompositeById(vendorIds);
  }

  public VendorId getVendorByEmail(VendorEmail email) {
    return vendorRepository.getVendorIdByEmail(email);
  }

  public VendorProfileComposite getUserWithVendorDetails(VendorEmail email) {

    UserInfoProjection userDetails = userExtSvc.getCurrentUserDetails();

    Optional<VendorProjection> vendorComposite = vendorRepository.getVendorCompositeById(email);

    if (vendorComposite.isPresent()) {
      return new VendorProfileComposite(
          userDetails.fullName(),
          userDetails.email(),
          userDetails.version(),
          vendorComposite.get());
    } else {
      return new VendorProfileComposite(
          userDetails.fullName(), userDetails.email(), userDetails.version());
    }
  }

  public void updateVendorProfile(VendorEmail vendorEmail, VendorUpdateProfileRequest request) {

    UserUpdateRequest updateRequest =
        new UserUpdateRequest(request.userFullName(), request.userVersion());
    userExtSvc.updateUserDetails(updateRequest);

    VendorProjection vendorInfo =
        vendorRepository.getVendorCompositeById(vendorEmail).orElseThrow();

    Vendor vendor = vendorRepository.findById(vendorInfo.id(), request.vendorVersion());

    vendor.update(request.vendorName(), request.phoneNumber());
  }
}
