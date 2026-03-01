package com.domain.vo;

import java.util.Objects;

public final class ProductDetails {

    private final String name;
    private final String description;
    private final Dimensions dimensions;

    public ProductDetails(String name, String description, Dimensions dimensions) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Product description cannot be null or empty");
        }
        if (dimensions == null) {
            throw new IllegalArgumentException("Dimensions cannot be null");
        }

        this.name = name.trim();
        this.description = description.trim();
        this.dimensions = dimensions;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Dimensions getDimensions() {
        return dimensions;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductDetails that = (ProductDetails) o;
        return name.equals(that.name) &&
                description.equals(that.description) &&
                dimensions.equals(that.dimensions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, description, dimensions);
    }

    @Override
    public String toString() {
        return name + " (" + description + ")";
    }
}
