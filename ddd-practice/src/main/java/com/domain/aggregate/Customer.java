package com.domain.aggregate;

import com.domain.vo.Address;
import com.domain.entity.OrderStatus;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class Customer {

    private final UUID id;
    private final String name;
    private Address address;
    private final Set<UUID> activeOrders;

    public Customer(String name, Address address) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be null or empty");
        }
        if (address == null) {
            throw new IllegalArgumentException("Customer address cannot be null");
        }
        this.id = UUID.randomUUID();
        this.name = name.trim();
        this.address = address;
        this.activeOrders = new HashSet<>();
    }

    public void changeAddress(Address newAddress) {
        if (newAddress == null) {
            throw new IllegalArgumentException("New address cannot be null");
        }
        this.address = newAddress;
    }

    public void addActiveOrder(UUID orderId) {
        if (orderId == null) {
            throw new IllegalArgumentException("Order ID cannot be null");
        }
        this.activeOrders.add(orderId);
    }

    public void completeOrder(UUID orderId) {
        if (orderId == null) {
            throw new IllegalArgumentException("Order ID cannot be null");
        }
        this.activeOrders.remove(orderId);
    }

    public boolean hasActiveOrders() {
        return !activeOrders.isEmpty();
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }

    public Set<UUID> getActiveOrders() {
        return Set.copyOf(activeOrders);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return id.equals(customer.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
