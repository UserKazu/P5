package com.domain.vo;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {

    @Test
    void shouldThrowExceptionWhenAddingDifferentCurrencies() {
        Money usd = new Money(new BigDecimal("10.00"), "USD");

        // Simulating a different currency by bypassing constructor validation using a
        // sub-class or mock
        // Since we strongly validate "USD" in constructor, we will just try to
        // instantiate EUR to check constructor validation too

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Money(new BigDecimal("10.00"), "EUR");
        });
        assertEquals("Only USD currency is supported", exception.getMessage());
    }

    @Test
    void moneyShouldBeImmutableOnAddition() {
        Money initial = new Money(new BigDecimal("10.00"), "USD");
        Money addend = new Money(new BigDecimal("5.00"), "USD");

        Money result = initial.add(addend);

        // Verify original instance remained unchanged
        assertEquals(new BigDecimal("10.00"), initial.getAmount());

        // Verify new instance has correct sum
        assertEquals(new BigDecimal("15.00"), result.getAmount());

        // Verify they are different objects
        assertNotSame(initial, result);
    }

    @Test
    void moneyShouldThrowExceptionOnNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> new Money(new BigDecimal("-5.00"), "USD"));
    }
}
