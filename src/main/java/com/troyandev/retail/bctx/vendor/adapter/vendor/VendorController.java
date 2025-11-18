package com.troyandev.retail.bctx.vendor.adapter.vendor;

import java.security.Principal;
import java.util.List;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Hidden;

import com.troyandev.retail.bctx.vendor.application.vendor.VendorAppSvc;
import com.troyandev.retail.bctx.vendor.application.vendor.VendorProfileComposite;
import com.troyandev.retail.bctx.vendor.application.vendor.VendorUpdateProfileRequest;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorCreationComposite;
import com.troyandev.retail.bctx.vendor.domain.composite.VendorProjection;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@RequestMapping("vendors")
public class VendorController implements ApiController {

  private final VendorAppSvc vendorAppSvc;

  VendorController(VendorAppSvc vendorAppSvc) {
    this.vendorAppSvc = vendorAppSvc;
  }

  @PostMapping
  @Transactional
  @Hidden
  public VendorId addVendor(@RequestBody @Valid VendorCreationComposite vendorCreationComposite) {
    return vendorAppSvc.createVendor(vendorCreationComposite);
  }

  @GetMapping
  @Hidden
  public List<VendorProjection> list(@Valid List<VendorId> vendorIds) {
    return vendorAppSvc.list(vendorIds);
  }

  @Hidden
  @GetMapping("/{id}")
  public VendorProjection findById(@PathVariable @Valid VendorId id) {
    return vendorAppSvc.findById(id);
  }

  @Hidden
  @GetMapping("/vendor-id")
  public VendorId getVendorIdByEmail(@RequestParam @Valid VendorEmail email) {
    return vendorAppSvc.getVendorByEmail(email);
  }

  @GetMapping("/for-current-user")
  public VendorProfileComposite getUserWithVendorDetails(Principal principal) {
    return vendorAppSvc.getUserWithVendorDetails(new VendorEmail(principal.getName()));
  }

  @Transactional
  @PostMapping("/for-current-user/update")
  public void updateVendorDetails(
      @RequestBody @Valid @NotNull VendorUpdateProfileRequest request, Principal principal) {
    vendorAppSvc.updateVendorProfile(new VendorEmail(principal.getName()), request);
  }
}
