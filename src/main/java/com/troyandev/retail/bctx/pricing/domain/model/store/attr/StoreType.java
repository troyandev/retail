package com.troyandev.retail.bctx.pricing.domain.model.store.attr;

import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;

/** Represents the type of store. */
public enum StoreType implements DomainAttribute {
  /** A traditional, permanent store with a fixed location. */
  STATIC,

  /** A seasonal or temporary store with limited time availability. */
  POPUP,

  /** A private sale or store with no time limit and no geolocation constraints. */
  PRIVATE
}
