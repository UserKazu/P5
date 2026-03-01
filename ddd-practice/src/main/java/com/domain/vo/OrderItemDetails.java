package com.domain.vo;

import java.util.Objects;
import java.util.UUID;

public final class OrderItemDetails {

    private final UUID productId;
    private final int quantity;
    private final Money unitPrice;

    public OrderItemDetails(UUID productId, int quantity, Money unitPrice) {
        if (productId == null) {
            throw new IllegalArgumentException("Product ID cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        if (unitPrice == null) {
            throw new IllegalArgumentException("Unit price cannot be null");
        }

        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public Money calculateTotal() {
        return unitPrice.multiply(quantity);
    }

    public UUID getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public Money getUnitPrice() {
        return unitPrice;
    }

    public OrderItemDetails mergeWith(OrderItemDetails other) {
        if (other == null) {
            throw new IllegalArgumentException("Cannot merge with null");
        }
        if (!this.productId.equals(other.productId)) {
            throw new IllegalArgumentException("Cannot merge different products");
        }
        if (!this.unitPrice.equals(other.unitPrice)) {
            throw new IllegalArgumentException("Cannot merge items with different prices");
        }
        return new OrderItemDetails(this.productId, this.quantity + other.quantity, this.unitPrice);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderItemDetails that = (OrderItemDetails) o;
        return quantity == that.quantity &&
                productId.equals(that.productId) &&
                unitPrice.equals(that.unitPrice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, quantity, unitPrice);
    }

    @Override
    public String toString() {
        return quantity + "x " + productId + " at " + unitPrice;
    }
}
