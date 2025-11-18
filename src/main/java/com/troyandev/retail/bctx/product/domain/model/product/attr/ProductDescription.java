package com.troyandev.retail.bctx.product.domain.model.product.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record ProductDescription(@JsonValue @Column(name = "description") @NotBlank String value)
    implements DomainAttribute {

}
