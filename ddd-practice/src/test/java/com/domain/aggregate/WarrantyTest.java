package com.domain.aggregate;

import com.domain.event.DomainEvent;
import com.domain.event.WarrantyActivatedEvent;
import com.domain.event.WarrantyClaimSubmittedEvent;
import com.domain.infrastructure.DomainEventPublisher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class WarrantyTest {

    private Warranty warranty;
    private UUID productId;
    private TestDomainEventPublisher testPublisher;

    @BeforeEach
    void setUp() {
        productId = UUID.randomUUID();
        warranty = new Warranty(productId);
        testPublisher = new TestDomainEventPublisher();
    }

    @Test
    void shouldRegisterWarrantyActivatedEventOnActivate() {
        warranty.activate();

        List<DomainEvent> events = warranty.getDomainEvents();
        assertEquals(1, events.size());

        DomainEvent event = events.get(0);
        assertInstanceOf(WarrantyActivatedEvent.class, event);

        WarrantyActivatedEvent activatedEvent = (WarrantyActivatedEvent) event;
        assertEquals(warranty.getId(), activatedEvent.getWarrantyId());

        assertTrue(warranty.isActive());
    }

    @Test
    void shouldRegisterWarrantyClaimSubmittedEventOnClaim() {
        warranty.activate();
        // clear the activation event to isolate the claim event test
        warranty.clearDomainEvents();

        warranty.submitClaim("Screen is cracked");

        List<DomainEvent> events = warranty.getDomainEvents();
        assertEquals(1, events.size());

        DomainEvent event = events.get(0);
        assertInstanceOf(WarrantyClaimSubmittedEvent.class, event);

        WarrantyClaimSubmittedEvent claimEvent = (WarrantyClaimSubmittedEvent) event;
        assertEquals(warranty.getId(), claimEvent.getWarrantyId());
        assertEquals("Screen is cracked", claimEvent.getDescription());
    }

    @Test
    void shouldClearDomainEventsAfterPublishing() {
        warranty.activate();
        warranty.submitClaim("Battery not holding charge");

        assertEquals(2, warranty.getDomainEvents().size());

        // Simulate a service picking up the aggregate, publishing events, and clearing
        // them
        for (DomainEvent event : warranty.getDomainEvents()) {
            testPublisher.publish(event);
        }
        warranty.clearDomainEvents();

        assertTrue(warranty.getDomainEvents().isEmpty());
        assertEquals(2, testPublisher.getPublishedEvents().size());

        assertInstanceOf(WarrantyActivatedEvent.class, testPublisher.getPublishedEvents().get(0));
        assertInstanceOf(WarrantyClaimSubmittedEvent.class, testPublisher.getPublishedEvents().get(1));
    }

    @Test
    void shouldThrowExceptionWhenClaimingOnInactiveWarranty() {
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            warranty.submitClaim("Broken button");
        });
        assertEquals("Cannot submit claim for an inactive warranty", exception.getMessage());
    }

    // A simple mock publisher to use in tests
    private static class TestDomainEventPublisher implements DomainEventPublisher {
        private final List<DomainEvent> publishedEvents = new ArrayList<>();

        @Override
        public void publish(DomainEvent event) {
            publishedEvents.add(event);
        }

        public List<DomainEvent> getPublishedEvents() {
            return publishedEvents;
        }
    }
}
