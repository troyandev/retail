package com.troyandev.retail.core.domain.service;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.troyandev.retail.core.buildingblock.domain.DomainEvent;
import com.troyandev.retail.core.buildingblock.domain.DomainService;

@Service
public class DomainEventPublisher implements DomainService {

  private final ApplicationEventPublisher eventPublisher;

  DomainEventPublisher(ApplicationEventPublisher eventPublisher) {
    this.eventPublisher = eventPublisher;
  }

  public void publish(DomainEvent event) {
    eventPublisher.publishEvent(event);
  }
}
