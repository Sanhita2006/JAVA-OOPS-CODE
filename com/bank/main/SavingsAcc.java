package com.bank.main;

import com.bank.accounts.AuditLogger;
import com.bank.accounts.BankAccount;

public class SavingsAcc extends BankAccount {
    private double interestRate;

    public SavingsAcc(String accountNumber, String holderName, double balance, double interestRate) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        AuditLogger.log("Interest added: " + interest + ". New balance: " + balance);
    }
}
