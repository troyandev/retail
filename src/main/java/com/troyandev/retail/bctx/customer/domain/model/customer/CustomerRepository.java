package com.troyandev.retail.bctx.customer.domain.model.customer;

import static com.troyandev.retail.bctx.customer.domain.model.customer.QCustomer.customer;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.troyandev.retail.bctx.customer.domain.composite.CustomerProjection;
import com.troyandev.retail.bctx.customer.domain.composite.QCustomerProjection;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerEmail;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerId;
import com.troyandev.retail.core.buildingblock.domain.entity.AbstractDomainRepository;

@Repository
public class CustomerRepository extends AbstractDomainRepository<Customer, CustomerId> {

  CustomerRepository() {
    super(customer, customer.id);
  }

  public List<CustomerProjection> findAll() {
    return select(
            new QCustomerProjection(
                customer.id,
                customer.name,
                customer.phoneNumber,
                customer.email,
                customer.addressId,
                customer.version))
        .fetch();
  }

  public CustomerProjection getCustomer(CustomerId customerId) {
    return checkExistent(
        select(
                new QCustomerProjection(
                    customer.id,
                    customer.name,
                    customer.phoneNumber,
                    customer.email,
                    customer.addressId,
                    customer.version))
            .where(customer.id.eq(customerId))
            .fetchOne(),
        customerId);
  }

  public Optional<CustomerProjection> getCustomer(CustomerEmail customerEmail) {
    return Optional.ofNullable(
        select(
                new QCustomerProjection(
                    customer.id,
                    customer.name,
                    customer.phoneNumber,
                    customer.email,
                    customer.addressId,
                    customer.version))
            .where(customer.email.eq(customerEmail))
            .fetchOne());
  }

  public CustomerId getCustomerIdByEmail(CustomerEmail email) {
    return checkExistent(select(customer.id).where(customer.email.eq(email)).fetchOne(), email);
  }

  public boolean exists(CustomerEmail customerEmail) {
    return select(customer.id).where(customer.email.eq(customerEmail)).fetchOne() != null;
  }
}
