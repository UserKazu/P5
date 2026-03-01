package com.domain.loyalty;

import java.util.UUID;

public class UserAccount {

    private UUID id;
    private String name;
    private int balance;

    public UserAccount(UUID id, String name, int initialBalance) {
        this.id = id;
        this.name = name;
        this.balance = initialBalance;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
}
