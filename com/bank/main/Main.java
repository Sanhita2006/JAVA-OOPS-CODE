package com.bank.main;

import com.bank.exception.InsufficientAmtException;
import com.bank.exception.InsufficientBlnceException;

public class Main {
    public static void main(String[] args) {
        SavingsAcc acc = new SavingsAcc("ACC101", "Arya", 5000.0, 5.0);
        acc.displayDetails();

        try {
            acc.deposit(1500.0);
            acc.withdraw(2000.0);
            acc.addInterest();
            System.out.println("Final Balance: " + acc.getBalance());

            // Exception test
            acc.withdraw(10000.0);
        } catch (InsufficientAmtException | InsufficientBlnceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
