package com.domain.loyalty;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class LoyaltyService {

    // Simulating a database table for transactions
    private final List<BonusTransaction> transactionHistory = new ArrayList<>();

    /**
     * "Earn" operation - Transaction Script logic for adding bonuses.
     */
    public void earnBonuses(UserAccount account, int amountToEarn) {
        if (amountToEarn <= 0) {
            throw new IllegalArgumentException("«Earn amount must be greater than zero»");
        }

        // Update user data holder
        int newBalance = account.getBalance() + amountToEarn;
        account.setBalance(newBalance);

        // Record transaction
        BonusTransaction transaction = new BonusTransaction(account.getId(), BonusTransaction.Type.EARN, amountToEarn);
        transactionHistory.add(transaction);

        System.out.println("«Successfully earned " + amountToEarn + " bonuses. New balance: " + newBalance + "»");
    }

    /**
     * "Spend" operation - Transaction Script logic for spending bonuses with
     * consistency check.
     */
    public void spendBonuses(UserAccount account, int amountToSpend) {
        if (amountToSpend <= 0) {
            throw new IllegalArgumentException("«Spend amount must be greater than zero»");
        }

        // Consistency check: check balance before execution
        if (account.getBalance() < amountToSpend) {
            throw new InsufficientBonusesException("«Insufficient bonuses! Current balance: " + account.getBalance()
                    + ", requested: " + amountToSpend + "»");
        }

        // Update user data holder
        int newBalance = account.getBalance() - amountToSpend;
        account.setBalance(newBalance);

        // Record transaction
        BonusTransaction transaction = new BonusTransaction(account.getId(), BonusTransaction.Type.SPEND,
                amountToSpend);
        transactionHistory.add(transaction);

        System.out.println("«Successfully spent " + amountToSpend + " bonuses. Remaining balance: " + newBalance + "»");
    }

    /**
     * Returns the history of operations for a specific user.
     */
    public List<BonusTransaction> getAccountHistory(UUID accountId) {
        return transactionHistory.stream()
                .filter(tx -> tx.getUserAccountId().equals(accountId))
                .collect(Collectors.toList());
    }

    /**
     * Print history for a specific user.
     */
    public void printAccountHistory(UUID accountId) {
        System.out.println("«--- Transaction History for account " + accountId + " ---»");
        List<BonusTransaction> history = getAccountHistory(accountId);
        if (history.isEmpty()) {
            System.out.println("«No transactions found»");
        } else {
            history.forEach(tx -> System.out.println("«" + tx.toString() + "»"));
        }
        System.out.println("«---------------------------------------------------»");
    }
}
