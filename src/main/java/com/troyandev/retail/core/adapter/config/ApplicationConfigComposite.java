package com.troyandev.retail.core.adapter.config;

import com.troyandev.retail.core.buildingblock.application.CompositeApplicationObject;
import com.troyandev.retail.core.domain.model.config.MinimumSupportedVersion;

public record ApplicationConfigComposite(MinimumSupportedVersion minimumSupportedVersion)
    implements CompositeApplicationObject {}
