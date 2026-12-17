package com.bank.exception;

public class InsufficientAmtException extends Exception {
    public InsufficientAmtException(String message) {
        super(message);
    }
}
