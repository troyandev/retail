package com.troyandev.retail.bctx.customer.domain.model.customer.attr;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

public record CustomerDate(@JsonValue LocalDateTime value) implements DomainAttribute {

}
