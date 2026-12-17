package com.bank.accounts;

import com.bank.exception.InsufficientAmtException;
import com.bank.exception.InsufficientBlnceException;

public class BankAccount {
    private String accountNumber;
    private String holderName;
    protected double balance;

    public BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        AuditLogger.log("Account created: " + accountNumber + " (" + holderName + ")");
    }

    public void deposit(double amount) throws InsufficientAmtException {
        if (amount <= 0) {
            throw new InsufficientAmtException("Deposit amount must be greater than 0.");
        }
        balance += amount;
        AuditLogger.log("Deposited " + amount + " into " + accountNumber + ". New balance: " + balance);
    }

    public void withdraw(double amount) throws InsufficientAmtException, InsufficientBlnceException {
        if (amount <= 0) {
            throw new InsufficientAmtException("Withdrawal amount must be greater than 0.");
        }
        if (amount > balance) {
            throw new InsufficientBlnceException("Insufficient balance! Available: " + balance);
        }
        balance -= amount;
        AuditLogger.log("Withdrew " + amount + " from " + accountNumber + ". New balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }

    public void displayDetails() {
        System.out.println("Account No: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}
