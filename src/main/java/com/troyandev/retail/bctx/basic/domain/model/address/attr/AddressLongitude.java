package com.troyandev.retail.bctx.basic.domain.model.address.attr;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Digits;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

@Embeddable
public record AddressLongitude(
    @Column(name = "longitude") @Digits(integer = 2, fraction = 15) @JsonValue BigDecimal value)
    implements DomainAttribute {

}
