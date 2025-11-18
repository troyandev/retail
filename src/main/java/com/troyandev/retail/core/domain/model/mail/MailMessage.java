package com.troyandev.retail.core.domain.model.mail;

import com.troyandev.retail.core.buildingblock.domain.DomainEvent;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;

public record MailMessage(UserEmail toEmail, String subject, String body) implements DomainEvent {}
