package com.troyandev.retail.bctx.customer.domain.model.customer;

import static java.util.Objects.requireNonNull;
import static lombok.AccessLevel.PACKAGE;
import static lombok.AccessLevel.PRIVATE;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerAddressId;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerEmail;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerId;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerName;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerPhoneNumber;
import com.troyandev.retail.core.buildingblock.domain.entity.AuditDomainEntity;

@Entity
@Table(name = "CUSTOMER", schema = "customer")
@Getter
@AllArgsConstructor(access = PRIVATE)
@Builder
@NoArgsConstructor(access = PACKAGE)
public class Customer extends AuditDomainEntity {

  @EmbeddedId private CustomerId id;

  private CustomerName name;

  private CustomerPhoneNumber phoneNumber;

  private CustomerEmail email;

  private CustomerAddressId addressId;

  Customer(
      CustomerName name,
      CustomerPhoneNumber phoneNumber,
      CustomerEmail email,
      CustomerAddressId addressId) {
    this.name = requireNonNull(name);
    this.phoneNumber = requireNonNull(phoneNumber);
    this.email = requireNonNull(email);
    this.addressId = requireNonNull(addressId);
  }
}
