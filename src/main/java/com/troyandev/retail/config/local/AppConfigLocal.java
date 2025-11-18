package com.troyandev.retail.config.local;

import lombok.extern.java.Log;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.mail.javamail.JavaMailSender;

import com.troyandev.retail.core.adapter.image.ImageExtServiceImpl;
import com.troyandev.retail.core.adapter.notification.email.EmailSender;
import com.troyandev.retail.core.application.image.ImageExtSvc;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;

import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;

@Log
@Configuration
@Profile("default")
public class AppConfigLocal {

  @Value("${aws.s3.bucket}")
  private String bucketName;

  @Value("${aws.s3.presign-url-duration-in-minutes}")
  private Integer presignUrlDurationInMinutes;

  @Bean
  ImageExtSvc imageExtSvcLocal() {

    ProfileCredentialsProvider credentialsProvider = ProfileCredentialsProvider.create();

    return new ImageExtServiceImpl(credentialsProvider, bucketName, presignUrlDurationInMinutes);
  }

  @Bean
  EmailSender emailSenderMock(JavaMailSender mailSender) {
    return (UserEmail toEmail, String subject, String body) ->
        log.info(
            "Email will be sent to " + toEmail.value() + " subject: " + subject + " body: " + body);
  }
}
