package com.troyandev.retail.bctx.vendor.domain.model.vendor;

import static java.util.Objects.requireNonNull;
import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorEmail;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorId;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorName;
import com.troyandev.retail.bctx.vendor.domain.model.vendor.attr.VendorPhoneNumber;
import com.troyandev.retail.core.buildingblock.domain.entity.AuditDomainEntity;

@Entity
@Table(name = "VENDOR", schema = "VENDOR")
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class Vendor extends AuditDomainEntity {

  @EmbeddedId private VendorId id;

  private VendorName name;

  private VendorPhoneNumber phoneNumber;

  private VendorEmail email;

  Vendor(VendorName name, VendorPhoneNumber phoneNumber, VendorEmail email) {
    this.name = requireNonNull(name);
    this.phoneNumber = requireNonNull(phoneNumber);
    this.email = requireNonNull(email);
  }

  public void update(VendorName vendorName, VendorPhoneNumber phoneNumber) {
    this.name = requireNonNull(vendorName);
    this.phoneNumber = requireNonNull(phoneNumber);
  }
}
