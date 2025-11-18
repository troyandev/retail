package com.troyandev.retail.bctx.customer.domain.model.customer.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record CustomerName(@NotBlank @Column(name = "name") @JsonValue String value)
    implements DomainAttribute {

}
