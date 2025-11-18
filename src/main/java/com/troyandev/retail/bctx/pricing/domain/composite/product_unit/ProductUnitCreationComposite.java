package com.troyandev.retail.bctx.pricing.domain.composite.product_unit;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitDescription;
import com.troyandev.retail.bctx.pricing.domain.model.product_unit.attr.ProductUnitName;
import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record ProductUnitCreationComposite(
    @NotNull @Valid ProductUnitName name, @NotNull @Valid ProductUnitDescription description)
    implements CompositeDomainObject {}
