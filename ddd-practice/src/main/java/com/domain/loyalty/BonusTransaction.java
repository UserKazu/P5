package com.domain.loyalty;

import java.time.Instant;
import java.util.UUID;

public class BonusTransaction {

    public enum Type {
        EARN,
        SPEND
    }

    private UUID id;
    private UUID userAccountId;
    private Type type;
    private int amount;
    private Instant timestamp;

    public BonusTransaction(UUID userAccountId, Type type, int amount) {
        this.id = UUID.randomUUID();
        this.userAccountId = userAccountId;
        this.type = type;
        this.amount = amount;
        this.timestamp = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserAccountId() {
        return userAccountId;
    }

    public Type getType() {
        return type;
    }

    public int getAmount() {
        return amount;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Transaction [" + timestamp + "] - Account: " + userAccountId + " | " + type + ": " + amount;
    }
}
