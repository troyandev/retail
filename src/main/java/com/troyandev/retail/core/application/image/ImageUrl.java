package com.troyandev.retail.core.application.image;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.application.ApplicationAttribute;

public record ImageUrl(@JsonValue String value) implements ApplicationAttribute {}
