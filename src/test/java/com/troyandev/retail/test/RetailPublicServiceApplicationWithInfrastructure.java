package com.troyandev.retail.test;

import org.springframework.boot.builder.SpringApplicationBuilder;

import com.troyandev.retail.RetailPublicServiceApplication;
import com.troyandev.retail.test.config.ContainersConfig;

public class RetailPublicServiceApplicationWithInfrastructure {

  public static void main(String[] args) {

    new SpringApplicationBuilder(RetailPublicServiceApplication.class, ContainersConfig.class)
        .profiles("test")
        .run(args);
  }
}
