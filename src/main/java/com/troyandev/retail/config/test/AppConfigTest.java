package com.troyandev.retail.config.test;

import lombok.extern.java.Log;

import java.util.Optional;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.mail.javamail.JavaMailSender;

import com.troyandev.retail.core.adapter.notification.email.EmailSender;
import com.troyandev.retail.core.application.image.ImageExtSvc;
import com.troyandev.retail.core.application.image.ImageUrl;
import com.troyandev.retail.core.domain.model.image.ImageKey;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;

@Log
@Configuration
@Profile("test")
public class AppConfigTest {

  @Bean
  EmailSender emailSenderMock(JavaMailSender mailSender) {
    return (UserEmail toEmail, String subject, String body) ->
        log.info(
            "Email will be sent to " + toEmail.value() + " subject: " + subject + " body: " + body);
  }

  @Bean
  ImageExtSvc imageExtSvcMock() {
    return new ImageExtSvc() {
      @Override
      public Optional<ImageKey> saveImage(byte[] bytes) {
        log.info("[TEST] Image will be saved");
        return Optional.of(new ImageKey("test-image-key"));
      }

      @Override
      public Optional<ImageUrl> getImageUrl(ImageKey imageKey) {
        if (imageKey == null) {
          return Optional.empty();
        } else {
          return Optional.of(new ImageUrl("https://test.image.url"));
        }
      }
    };
  }
}
