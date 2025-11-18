package com.troyandev.retail.core.domain.composite;

import com.troyandev.retail.core.buildingblock.domain.CompositeDomainObject;

public record JwtComposite(String token, long expiresIn, long expiresAt)
    implements CompositeDomainObject {}
