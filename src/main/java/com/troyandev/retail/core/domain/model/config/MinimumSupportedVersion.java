package com.troyandev.retail.core.domain.model.config;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

/** Minimum supported version for mobile applciation. */
public record MinimumSupportedVersion(@JsonValue String value) implements DomainAttribute {

}
