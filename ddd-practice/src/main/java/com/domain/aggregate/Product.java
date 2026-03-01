package com.domain.aggregate;

import com.domain.vo.Money;
import com.domain.vo.ProductDetails;

import java.util.Objects;
import java.util.UUID;

public class Product {

    private final UUID id;
    private final ProductDetails details;
    private Money price;
    private int stock;

    public Product(ProductDetails details, Money price, int initialStock) {
        if (details == null) {
            throw new IllegalArgumentException("Product details cannot be null");
        }
        if (price == null) {
            throw new IllegalArgumentException("Price cannot be null");
        }
        if (initialStock < 0) {
            throw new IllegalArgumentException("Initial stock cannot be negative");
        }
        this.id = UUID.randomUUID();
        this.details = details;
        this.price = price;
        this.stock = initialStock;
    }

    public void updatePrice(Money newPrice) {
        if (newPrice == null) {
            throw new IllegalArgumentException("New price cannot be null");
        }
        this.price = newPrice;
    }

    public void decreaseStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity to decrease must be greater than zero");
        }
        if (this.stock < quantity) {
            throw new IllegalStateException("Insufficient stock to decrease by " + quantity);
        }
        this.stock -= quantity;
    }

    public void increaseStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity to increase must be greater than zero");
        }
        this.stock += quantity;
    }

    public UUID getId() {
        return id;
    }

    public ProductDetails getDetails() {
        return details;
    }

    public Money getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id.equals(product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
