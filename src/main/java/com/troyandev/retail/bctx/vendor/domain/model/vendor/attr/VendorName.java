package com.troyandev.retail.bctx.vendor.domain.model.vendor.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record VendorName(@JsonValue @Column(name = "name") String value)
    implements DomainAttribute {

}
