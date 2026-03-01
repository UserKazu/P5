package com.domain.aggregate;

import com.domain.entity.OrderStatus;
import com.domain.vo.Dimensions;
import com.domain.vo.Money;
import com.domain.vo.ProductDetails;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    private Order order;
    private Product product1;

    @BeforeEach
    void setUp() {
        order = new Order(UUID.randomUUID());

        Dimensions dims = new Dimensions(10, 10, 10);
        ProductDetails details = new ProductDetails("Mouse", "Wireless Mouse", dims);
        Money price = new Money(new BigDecimal("50.00"), "USD");
        product1 = new Product(details, price, 100);
    }

    @Test
    void shouldAddItemSuccessfullyWhenOrderIsCreated() {
        order.addItem(product1, 2);

        assertEquals(1, order.getItems().size());
        assertEquals(new BigDecimal("100.00"), order.calculateTotalPrice().getAmount());

        // Verify product stock was decreased
        assertEquals(98, product1.getStock());
    }

    @Test
    void shouldThrowExceptionWhenAddingItemToShippedOrder() {
        // Change state to shipped
        order.changeStatus(OrderStatus.SHIPPED);

        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            order.addItem(product1, 1);
        });
        assertTrue(exception.getMessage().contains("Cannot add items to an order with status: SHIPPED"));

        // Verify product stock was NOT decreased
        assertEquals(100, product1.getStock());
    }
}
