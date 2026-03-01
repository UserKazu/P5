package com.domain.loyalty;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class LoyaltyServiceTest {

    private LoyaltyService loyaltyService;
    private UserAccount account;

    @BeforeEach
    void setUp() {
        loyaltyService = new LoyaltyService();
        account = new UserAccount(UUID.randomUUID(), "Test User", 100);
    }

    @Test
    void shouldIncreaseBalanceAndRecordTransactionWhenEarnBonuses() {
        loyaltyService.earnBonuses(account, 50);

        assertEquals(150, account.getBalance(), "«Balance should increase after earning bonuses»");

        List<BonusTransaction> history = loyaltyService.getAccountHistory(account.getId());
        assertEquals(1, history.size(), "«History should contain 1 transaction»");

        BonusTransaction tx = history.get(0);
        assertEquals(BonusTransaction.Type.EARN, tx.getType(), "«Transaction type should be EARN»");
        assertEquals(50, tx.getAmount(), "«Transaction amount should match»");
    }

    @Test
    void shouldDecreaseBalanceAndRecordTransactionWhenSpendBonuses() {
        loyaltyService.spendBonuses(account, 40);

        assertEquals(60, account.getBalance(), "«Balance should decrease after spending bonuses»");

        List<BonusTransaction> history = loyaltyService.getAccountHistory(account.getId());
        assertEquals(1, history.size(), "«History should contain 1 transaction»");

        BonusTransaction tx = history.get(0);
        assertEquals(BonusTransaction.Type.SPEND, tx.getType(), "«Transaction type should be SPEND»");
        assertEquals(40, tx.getAmount(), "«Transaction amount should match»");
    }

    @Test
    void shouldThrowExceptionWhenSpendingMoreBonusesThanAvailable() {
        InsufficientBonusesException exception = assertThrows(InsufficientBonusesException.class, () -> {
            loyaltyService.spendBonuses(account, 150);
        }, "«Should throw InsufficientBonusesException on overspending»");

        assertTrue(exception.getMessage().contains("«Insufficient bonuses!"),
                "«Exception should contain formatted error message»");

        // Balance remains unchanged
        assertEquals(100, account.getBalance(), "«Balance should remain unchanged after failed transaction»");

        // No transaction should be recorded
        List<BonusTransaction> history = loyaltyService.getAccountHistory(account.getId());
        assertTrue(history.isEmpty(), "«No transaction should be recorded on failure»");
    }

    @Test
    void shouldReturnCorrectTransactionHistory() {
        loyaltyService.earnBonuses(account, 20);
        loyaltyService.spendBonuses(account, 30);
        loyaltyService.earnBonuses(account, 10);

        List<BonusTransaction> history = loyaltyService.getAccountHistory(account.getId());

        assertEquals(3, history.size(), "«History should contain all 3 transactions»");

        assertEquals(BonusTransaction.Type.EARN, history.get(0).getType());
        assertEquals(20, history.get(0).getAmount());

        assertEquals(BonusTransaction.Type.SPEND, history.get(1).getType());
        assertEquals(30, history.get(1).getAmount());

        assertEquals(BonusTransaction.Type.EARN, history.get(2).getType());
        assertEquals(10, history.get(2).getAmount());

        assertEquals(100, account.getBalance(), "«Final balance should be correctly calculated»");
    }
}
