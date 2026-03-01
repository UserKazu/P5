package com.domain.loyalty;

public class InsufficientBonusesException extends RuntimeException {
    public InsufficientBonusesException(String message) {
        super(message);
    }
}
