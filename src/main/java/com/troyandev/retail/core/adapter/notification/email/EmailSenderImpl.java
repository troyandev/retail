package com.troyandev.retail.core.adapter.notification.email;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import com.troyandev.retail.core.domain.model.security.user.UserEmail;

/**
 * EmailSender implementation that uses JavaMailSender to send simple emails.
 *
 * @see com.troyandev.retail.config.AppConfig#emailSender(JavaMailSender, String)
 * @see com.troyandev.retail.config.AppConfig#emailSenderMock()
 */
public class EmailSenderImpl implements EmailSender {

  private final JavaMailSender mailSender;

  private final String fromEmail;

  public EmailSenderImpl(JavaMailSender mailSender, String fromEmail) {
    this.mailSender = mailSender;
    this.fromEmail = fromEmail;
  }

  @Override
  public void sendSimpleEmail(UserEmail toEmail, String subject, String body) {
    SimpleMailMessage message = new SimpleMailMessage();
    message.setFrom(fromEmail);
    message.setTo(toEmail.value());
    message.setSubject(subject);
    message.setText(body);
    mailSender.send(message);
  }
}
