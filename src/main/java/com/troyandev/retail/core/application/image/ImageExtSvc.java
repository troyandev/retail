package com.troyandev.retail.core.application.image;

import java.util.Optional;

import jakarta.annotation.Nullable;

import com.troyandev.retail.core.buildingblock.application.ApplicationExternalService;
import com.troyandev.retail.core.domain.model.image.ImageKey;

public interface ImageExtSvc extends ApplicationExternalService {

  public Optional<ImageKey> saveImage(byte[] bytes);

  public Optional<ImageUrl> getImageUrl(@Nullable ImageKey imageKey);
}
