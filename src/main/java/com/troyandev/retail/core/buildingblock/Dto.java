package com.troyandev.retail.core.buildingblock;

import java.io.Serializable;

/**
 * Marker interface for Data Transfer Objects (DTOs). DTOs are used to transfer data between
 * different layers of an application. They are typically simple objects that do not contain any
 * business logic.
 */
public interface Dto extends BuildingBlock, Serializable {}
