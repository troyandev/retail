package com.troyandev.retail.core.adapter.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.troyandev.retail.core.buildingblock.adapter.ApiController;
import com.troyandev.retail.core.domain.model.config.MinimumSupportedVersion;

@RequestMapping("/api/config")
@RestController
public class ConfigController implements ApiController {

  private final MinimumSupportedVersion minimumSupportedVersion;

  ConfigController(
      @Value("${retail.config.mobile.minimum-supported-version}")
          MinimumSupportedVersion minimumSupportedVersion) {
    this.minimumSupportedVersion = minimumSupportedVersion;
  }

  @GetMapping
  public ApplicationConfigComposite getConfig() {
    return new ApplicationConfigComposite(minimumSupportedVersion);
  }
}
