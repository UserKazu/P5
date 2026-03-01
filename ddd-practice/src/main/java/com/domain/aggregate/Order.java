package com.domain.aggregate;

import com.domain.entity.OrderItem;
import com.domain.entity.OrderStatus;
import com.domain.vo.Money;
import com.domain.vo.OrderItemDetails;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Order {

    private final UUID id;
    private final UUID customerId;
    private final List<OrderItem> items;
    private OrderStatus status;

    public Order(UUID customerId) {
        if (customerId == null) {
            throw new IllegalArgumentException("Customer ID cannot be null");
        }
        this.id = UUID.randomUUID();
        this.customerId = customerId;
        this.items = new ArrayList<>();
        this.status = OrderStatus.CREATED;
    }

    public void addItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        if (status == OrderStatus.SHIPPED || status == OrderStatus.DELIVERED || status == OrderStatus.CANCELLED) {
            throw new IllegalStateException("Cannot add items to an order with status: " + status);
        }

        OrderItemDetails details = new OrderItemDetails(product.getId(), quantity, product.getPrice());
        OrderItem newItem = new OrderItem(details);

        // Decrease stock in the Product aggregate according to business rules
        product.decreaseStock(quantity);

        // Check if item for this product already exists and merge it, or add a new one
        for (int i = 0; i < items.size(); i++) {
            OrderItem currentItem = items.get(i);
            if (currentItem.getDetails().getProductId().equals(product.getId())) {
                OrderItem mergedItem = currentItem.mergeWith(newItem);
                items.set(i, mergedItem);
                return;
            }
        }

        items.add(newItem);
    }

    public Money calculateTotalPrice() {
        Money total = new Money(BigDecimal.ZERO, "USD");
        for (OrderItem item : items) {
            total = total.add(item.getDetails().calculateTotal());
        }
        return total;
    }

    public void changeStatus(OrderStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("New status cannot be null");
        }
        if (this.status == OrderStatus.SHIPPED && (newStatus == OrderStatus.CREATED || newStatus == OrderStatus.PAID
                || newStatus == OrderStatus.CANCELLED)) {
            throw new IllegalStateException("Cannot change status from SHIPPED to " + newStatus);
        }
        if (this.status == OrderStatus.DELIVERED) {
            throw new IllegalStateException("Cannot change status of a DELIVERED order");
        }
        if (this.status == OrderStatus.CANCELLED) {
            throw new IllegalStateException("Cannot change status of a CANCELLED order");
        }

        this.status = newStatus;
    }

    public UUID getId() {
        return id;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public List<OrderItem> getItems() {
        // Defensive copying
        return Collections.unmodifiableList(new ArrayList<>(items));
    }

    public OrderStatus getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Order order = (Order) o;
        return id.equals(order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
