package com.domain.aggregate;

import com.domain.vo.Dimensions;
import com.domain.vo.Money;
import com.domain.vo.ProductDetails;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    private Product product;

    @BeforeEach
    void setUp() {
        Dimensions dims = new Dimensions(10, 10, 10);
        ProductDetails details = new ProductDetails("Laptop", "Gaming Laptop", dims);
        Money price = new Money(new BigDecimal("1500.00"), "USD");
        product = new Product(details, price, 10);
    }

    @Test
    void shouldDecreaseStockSuccessfullyWhenSufficient() {
        product.decreaseStock(3);
        assertEquals(7, product.getStock());
    }

    @Test
    void shouldThrowExceptionWhenDecreasingMoreThanAvailableStock() {
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            product.decreaseStock(15);
        });
        assertEquals("Insufficient stock to decrease by 15", exception.getMessage());

        // Verify stock was not changed
        assertEquals(10, product.getStock());
    }

    @Test
    void shouldThrowExceptionWhenDecreasingNegativeQuantity() {
        assertThrows(IllegalArgumentException.class, () -> product.decreaseStock(-5));
    }
}
