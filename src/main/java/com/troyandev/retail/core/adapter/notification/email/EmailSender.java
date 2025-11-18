package com.troyandev.retail.core.adapter.notification.email;

import com.troyandev.retail.core.domain.model.security.user.UserEmail;

public interface EmailSender {

  public void sendSimpleEmail(UserEmail toEmail, String subject, String body);
}
