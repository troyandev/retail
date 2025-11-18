package com.troyandev.retail.core.adapter.notification.email;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

import com.troyandev.retail.core.domain.model.mail.MailMessage;

@Component
public class MailMessageListener {

  private final EmailSender emailSender;

  MailMessageListener(EmailSender emailSender) {
    this.emailSender = emailSender;
  }

  @TransactionalEventListener
  public void onMailSend(MailMessage message) {
    emailSender.sendSimpleEmail(message.toEmail(), message.subject(), message.body());
  }
}
