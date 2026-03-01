package com.domain.infrastructure;

import com.domain.event.DomainEvent;

public interface DomainEventPublisher {
    void publish(DomainEvent event);
}
