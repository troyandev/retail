package com.troyandev.retail.config.prod;

import lombok.extern.java.Log;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.mail.javamail.JavaMailSender;

import com.troyandev.retail.core.adapter.image.ImageExtServiceImpl;
import com.troyandev.retail.core.adapter.notification.email.EmailSender;
import com.troyandev.retail.core.adapter.notification.email.EmailSenderImpl;
import com.troyandev.retail.core.application.image.ImageExtSvc;

import software.amazon.awssdk.auth.credentials.InstanceProfileCredentialsProvider;

@Log
@Configuration
@Profile({"prod"})
public class AppConfigProd {

  @Value("${aws.s3.bucket}")
  private String bucketName;

  @Value("${aws.s3.presign-url-duration-in-minutes}")
  private Integer presignUrlDurationInMinutes;

  @Value("${spring.mail.username}")
  private String fromEmail;

  @Bean
  ImageExtSvc imageExtSvc() {

    InstanceProfileCredentialsProvider instanceProfileCredentialsProvider =
        InstanceProfileCredentialsProvider.create();

    return new ImageExtServiceImpl(
        instanceProfileCredentialsProvider, bucketName, presignUrlDurationInMinutes);
  }

  @Bean
  EmailSender emailSender(JavaMailSender mailSender) {
    return new EmailSenderImpl(mailSender, fromEmail);
  }
}
