package com.troyandev.retail.bctx.customer.application.customer;

import java.util.List;
import java.util.Optional;

import jakarta.validation.ValidationException;

import org.springframework.stereotype.Service;

import com.troyandev.retail.bctx.basic.domain.composite.AddressProjection;
import com.troyandev.retail.bctx.basic.domain.model.address.attr.AddressId;
import com.troyandev.retail.bctx.customer.application.composite.CustomerCreationForCurrentUserComposite;
import com.troyandev.retail.bctx.customer.application.composite.CustomerProfileComposite;
import com.troyandev.retail.bctx.customer.application.composite.CustomerWithAddressComposite;
import com.troyandev.retail.bctx.customer.application.ext.BasicExtAppSvc;
import com.troyandev.retail.bctx.customer.application.ext.UserExtSvc;
import com.troyandev.retail.bctx.customer.domain.composite.CustomerCreationComposite;
import com.troyandev.retail.bctx.customer.domain.composite.CustomerProjection;
import com.troyandev.retail.bctx.customer.domain.model.customer.Customer;
import com.troyandev.retail.bctx.customer.domain.model.customer.CustomerFactory;
import com.troyandev.retail.bctx.customer.domain.model.customer.CustomerRepository;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerAddressId;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerEmail;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerId;
import com.troyandev.retail.core.buildingblock.application.ApplicationService;
import com.troyandev.retail.core.domain.composite.UserInfoProjection;

@Service
public class CustomerAppSvc implements ApplicationService {

  private final CustomerFactory customerFactory;

  private final CustomerRepository customerRepository;

  private final BasicExtAppSvc basicExtAppService;

  private final UserExtSvc userExtSvc;

  CustomerAppSvc(
      CustomerFactory customerFactory,
      CustomerRepository customerRepository,
      BasicExtAppSvc basicExtAppService,
      UserExtSvc userExtSvc) {
    this.customerFactory = customerFactory;
    this.customerRepository = customerRepository;
    this.basicExtAppService = basicExtAppService;
    this.userExtSvc = userExtSvc;
  }

  public List<CustomerProjection> getCustomers() {
    return customerRepository.findAll();
  }

  public CustomerId addCustomer(CustomerCreationComposite customerCreationComposite) {

    checkIfCustomerEmailIsNotExists(customerCreationComposite.email());
    checkIfAddressExists(customerCreationComposite.addressId());

    return saveCustomer(customerCreationComposite);
  }

  public CustomerId addCustomer(
      CustomerCreationForCurrentUserComposite request, CustomerEmail customerEmail) {

    if (checkIfCustomerEmailIsNotExists(customerEmail)) {
      return null;
    }

    AddressId addressId = basicExtAppService.addAddress(request.address());

    CustomerCreationComposite customerCreationComposite =
        new CustomerCreationComposite(
            request.name(),
            request.phoneNumber(),
            customerEmail,
            CustomerAddressId.fromAddressId(addressId));
    return saveCustomer(customerCreationComposite);
  }

  private CustomerId saveCustomer(CustomerCreationComposite customerCreationComposite) {
    Customer customer = customerFactory.create(customerCreationComposite);
    customerRepository.save(customer);
    return customer.getId();
  }

  private boolean checkIfCustomerEmailIsNotExists(CustomerEmail email) {
    return customerRepository.exists(email); // TODO Change customer sign in behavour
  }

  private void checkIfAddressExists(CustomerAddressId customerAddressId) {
    if (!basicExtAppService.exists(customerAddressId)) {
      throw new ValidationException("Address is not exists for " + customerAddressId);
    }
  }

  public CustomerId getCustomerByEmail(CustomerEmail email) {
    return customerRepository.getCustomerIdByEmail(email);
  }

  public CustomerWithAddressComposite getCustomerWithAddress(CustomerId customerId) {
    CustomerProjection customer = customerRepository.getCustomer(customerId);
    AddressProjection address = basicExtAppService.getAddress(customer.addressId());
    return getCustomerWithAddress(customer, address);
  }

  private CustomerWithAddressComposite getCustomerWithAddress(
      CustomerProjection customer, AddressProjection address) {
    return new CustomerWithAddressComposite(
        customer.id(),
        customer.name(),
        customer.phoneNumber(),
        customer.email(),
        address,
        customer.version());
  }

  public CustomerProfileComposite getCustomerWithAddress(CustomerEmail customerEmail) {
    Optional<CustomerProjection> customer = customerRepository.getCustomer(customerEmail);

    UserInfoProjection userDetails = userExtSvc.getCurrentUserDetails();

    if (customer.isPresent()) {
      CustomerProjection customerComposite = customer.get();
      AddressProjection address = basicExtAppService.getAddress(customerComposite.addressId());
      CustomerWithAddressComposite customerWithAddress =
          getCustomerWithAddress(customerComposite, address);
      return new CustomerProfileComposite(
          userDetails.email(), userDetails.fullName(), userDetails.version(), customerWithAddress);
    } else {
      return new CustomerProfileComposite(
          userDetails.email(), userDetails.fullName(), userDetails.version());
    }
  }
}
