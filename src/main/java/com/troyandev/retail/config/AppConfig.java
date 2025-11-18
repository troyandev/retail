package com.troyandev.retail.config;

import lombok.extern.java.Log;

import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.core.convert.converter.ConverterFactory;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

@Log
@Configuration
public class AppConfig {

  /** global date format used by {@link AppConfig}. */
  private static final String DATE_FORMAT = "yyyy-MM-dd";

  /** global date time format used by {@link AppConfig}. */
  private static final String DATE_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";

  @Value("${project.version}")
  private String projectVersion;

  @Value("${build.timestamp}")
  private String buildTimestamp;

  @Bean
  ConverterFactory<String, Record> converterFactory() {
    return new ConverterFactory<>() {
      @Override
      public <T extends Record> Converter<String, T> getConverter(Class<T> targetType) {

        return source -> {
          var components = targetType.getRecordComponents();

          if (components.length != 1) {
            throw new IllegalArgumentException("Record must have exactly one field: " + targetType);
          }

          Class<?> componentType = components[0].getType();
          // Use Spring's built-in ConversionService to convert the string to the inner type
          Object value =
              org.springframework.core.convert.support.DefaultConversionService.getSharedInstance()
                  .convert(source, componentType);

          try {
            return targetType.getDeclaredConstructor(componentType).newInstance(value);
          } catch (Exception e) {
            throw new IllegalArgumentException("Failed to create record: " + targetType, e);
          }
        };
      }
    };
  }

  @Bean
  Jackson2ObjectMapperBuilderCustomizer jsonCustomizer() {
    return builder -> {
      builder.simpleDateFormat(DATE_TIME_FORMAT);
      builder.serializers(new LocalDateSerializer(DateTimeFormatter.ofPattern(DATE_FORMAT)));
      builder.serializers(
          new LocalDateTimeSerializer(DateTimeFormatter.ofPattern(DATE_TIME_FORMAT)));
    };
  }

  @Bean
  OpenAPI openApi() {
    return new OpenAPI()
        .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"))
        .components(
            new Components().addSecuritySchemes("Bearer Authentication", createApiKeyScheme()))
        .info(
            new Info()
                .title("Retail REST API")
                .version(projectVersion.replace("SNAPSHOT", buildTimestamp + " UTC")));
  }

  private SecurityScheme createApiKeyScheme() {
    return new SecurityScheme().type(SecurityScheme.Type.HTTP).bearerFormat("JWT").scheme("bearer");
  }
}
