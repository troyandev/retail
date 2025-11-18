package com.troyandev.retail.bctx.vendor.domain.model.vendor.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Email;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record VendorEmail(@Email @Column(name = "email") @JsonValue String value)
    implements DomainAttribute {

}
