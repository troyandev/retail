package com.troyandev.retail.bctx.vendor.domain.model.vendor.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.SequenceGenerator;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record VendorId(
    @SequenceGenerator(
            name = "vendor_id_seq",
            sequenceName = "vendor_id_seq",
            schema = "vendor",
            allocationSize = 1)
        @GeneratedValue(generator = "vendor_id_seq")
        @Column(name = "id")
        @JsonValue
        Integer value)
    implements DomainAttribute {

  public VendorId(String value) {
    this(Integer.valueOf(value));
  }
}
