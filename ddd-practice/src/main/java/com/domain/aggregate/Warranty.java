package com.domain.aggregate;

import com.domain.event.DomainEvent;
import com.domain.event.WarrantyActivatedEvent;
import com.domain.event.WarrantyClaimSubmittedEvent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Warranty {

    private final UUID id;
    private final UUID productId;
    private boolean isActive;
    // Internal list of domain events
    private final List<DomainEvent> domainEvents;

    public Warranty(UUID productId) {
        if (productId == null) {
            throw new IllegalArgumentException("Product ID cannot be null");
        }
        this.id = UUID.randomUUID();
        this.productId = productId;
        this.isActive = false;
        this.domainEvents = new ArrayList<>();
    }

    public void activate() {
        if (this.isActive) {
            throw new IllegalStateException("Warranty is already active");
        }
        this.isActive = true;

        // Register the domain event
        this.domainEvents.add(new WarrantyActivatedEvent(this.id));
    }

    public void submitClaim(String description) {
        if (!this.isActive) {
            throw new IllegalStateException("Cannot submit claim for an inactive warranty");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Claim description cannot be blank");
        }

        // Register the domain event
        this.domainEvents.add(new WarrantyClaimSubmittedEvent(this.id, description));
    }

    public UUID getId() {
        return id;
    }

    public UUID getProductId() {
        return productId;
    }

    public boolean isActive() {
        return isActive;
    }

    public List<DomainEvent> getDomainEvents() {
        // Return an unmodifiable view of events to prevent external modification
        return Collections.unmodifiableList(domainEvents);
    }

    public void clearDomainEvents() {
        // Called after events have been successfully published
        this.domainEvents.clear();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Warranty warranty = (Warranty) o;
        return id.equals(warranty.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
