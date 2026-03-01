package com.domain.event;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class WarrantyClaimSubmittedEvent implements DomainEvent {

    private final UUID eventId;
    private final Instant occurredOn;
    private final UUID warrantyId;
    private final String description;

    public WarrantyClaimSubmittedEvent(UUID warrantyId, String description) {
        if (warrantyId == null) {
            throw new IllegalArgumentException("Warranty ID cannot be null");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be null or empty");
        }
        this.eventId = UUID.randomUUID();
        this.occurredOn = Instant.now();
        this.warrantyId = warrantyId;
        this.description = description.trim();
    }

    @Override
    public UUID getEventId() {
        return eventId;
    }

    @Override
    public Instant getOccurredOn() {
        return occurredOn;
    }

    public UUID getWarrantyId() {
        return warrantyId;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        WarrantyClaimSubmittedEvent that = (WarrantyClaimSubmittedEvent) o;
        return eventId.equals(that.eventId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(eventId);
    }
}
