package com.domain.event;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class WarrantyActivatedEvent implements DomainEvent {

    private final UUID eventId;
    private final Instant occurredOn;
    private final UUID warrantyId;

    public WarrantyActivatedEvent(UUID warrantyId) {
        if (warrantyId == null) {
            throw new IllegalArgumentException("Warranty ID cannot be null");
        }
        this.eventId = UUID.randomUUID();
        this.occurredOn = Instant.now();
        this.warrantyId = warrantyId;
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

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        WarrantyActivatedEvent that = (WarrantyActivatedEvent) o;
        return eventId.equals(that.eventId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(eventId);
    }
}
