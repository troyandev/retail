package com.troyandev.retail.core.adapter.image;

import static org.springframework.http.MediaType.APPLICATION_OCTET_STREAM_VALUE;
import static org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE;

import java.io.IOException;
import java.util.Optional;

import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import com.troyandev.retail.core.application.image.ImageExtSvc;
import com.troyandev.retail.core.domain.model.image.ImageKey;

@RestController
public class ImageUploadController {

  private final ImageExtSvc imageService;

  ImageUploadController(ImageExtSvc imageService) {
    this.imageService = imageService;
  }

  @ApiResponse(
      responseCode = "200",
      description =
          "Return image key. Image key can be used by other entities, "
              + "like stores, products, product offers...")
  @PostMapping(value = "/upload", consumes = MULTIPART_FORM_DATA_VALUE)
  public ImageKey uploadImage(
      @Parameter(content = @Content(mediaType = APPLICATION_OCTET_STREAM_VALUE)) @NotNull
          MultipartFile file)
      throws IOException {

    Optional<ImageKey> imageKey = imageService.saveImage(file.getBytes());

    return imageKey.orElseThrow();
  }
}
