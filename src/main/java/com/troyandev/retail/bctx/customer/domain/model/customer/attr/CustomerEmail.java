package com.troyandev.retail.bctx.customer.domain.model.customer.attr;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Email;

import com.fasterxml.jackson.annotation.JsonValue;
import com.troyandev.retail.core.buildingblock.domain.value.DomainAttribute;
import com.troyandev.retail.core.domain.model.security.user.UserEmail;

@Embeddable
public record CustomerEmail(@Email @Column(name = "email") @JsonValue String value)
    implements DomainAttribute {


  public UserEmail toUserEmail() {
    return new UserEmail(value);
  }
}
