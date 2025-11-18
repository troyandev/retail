package com.troyandev.retail.bctx.customer.adapter.customer;

import java.security.Principal;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Hidden;

import com.troyandev.retail.bctx.customer.application.composite.CustomerCreationForCurrentUserComposite;
import com.troyandev.retail.bctx.customer.application.composite.CustomerProfileComposite;
import com.troyandev.retail.bctx.customer.application.composite.CustomerWithAddressComposite;
import com.troyandev.retail.bctx.customer.application.customer.CustomerAppSvc;
import com.troyandev.retail.bctx.customer.domain.composite.CustomerCreationComposite;
import com.troyandev.retail.bctx.customer.domain.composite.CustomerProjection;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerEmail;
import com.troyandev.retail.bctx.customer.domain.model.customer.attr.CustomerId;
import com.troyandev.retail.core.buildingblock.adapter.ApiController;

@RestController
@RequestMapping(path = "customers")
public class CustomerController implements ApiController {

  private final CustomerAppSvc customerAppSvc;

  CustomerController(CustomerAppSvc customerAppSvc) {
    this.customerAppSvc = customerAppSvc;
  }

  @Hidden
  @GetMapping
  public Iterable<CustomerProjection> getCustomers() {
    return customerAppSvc.getCustomers();
  }

  @PostMapping
  @Transactional
  public CustomerId addCustomer(
      @RequestBody @Valid CustomerCreationComposite customerCreationComposite) {
    return customerAppSvc.addCustomer(customerCreationComposite);
  }

  @PostMapping("/for-current-user")
  @Transactional
  public CustomerId addCustomerForCurrentUser(
      @RequestBody @Valid CustomerCreationForCurrentUserComposite customerCreationComposite,
      Principal principal) {
    CustomerEmail customerEmail = new CustomerEmail(principal.getName());
    return customerAppSvc.addCustomer(customerCreationComposite, customerEmail);
  }

  @GetMapping("/for-current-user")
  public CustomerProfileComposite getCustomerForCurrentUser(Principal principal) {
    CustomerEmail customerEmail = new CustomerEmail(principal.getName());
    return customerAppSvc.getCustomerWithAddress(customerEmail);
  }

  @Hidden
  @GetMapping("/customer-id")
  public CustomerId getCustomerIdByEmail(@RequestParam @Valid CustomerEmail email) {
    return customerAppSvc.getCustomerByEmail(email);
  }

  @Hidden
  public CustomerWithAddressComposite getCustomerWithAddress(@Valid CustomerId customerId) {
    return customerAppSvc.getCustomerWithAddress(customerId);
  }
}
