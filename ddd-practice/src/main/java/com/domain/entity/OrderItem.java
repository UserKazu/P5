package com.domain.entity;

import com.domain.vo.OrderItemDetails;

import java.util.Objects;
import java.util.UUID;

public class OrderItem {

    private final UUID id;
    private final OrderItemDetails details;

    public OrderItem(OrderItemDetails details) {
        if (details == null) {
            throw new IllegalArgumentException("OrderItemDetails cannot be null");
        }
        this.id = UUID.randomUUID();
        this.details = details;
    }

    private OrderItem(UUID id, OrderItemDetails details) {
        this.id = id;
        this.details = details;
    }

    public OrderItem mergeWith(OrderItem other) {
        if (other == null) {
            throw new IllegalArgumentException("Cannot merge with null");
        }
        return new OrderItem(this.id, this.details.mergeWith(other.details));
    }

    public UUID getId() {
        return id;
    }

    public OrderItemDetails getDetails() {
        return details;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderItem orderItem = (OrderItem) o;
        return id.equals(orderItem.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
