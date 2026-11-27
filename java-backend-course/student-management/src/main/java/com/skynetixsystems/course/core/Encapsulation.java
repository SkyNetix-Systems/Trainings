package com.skynetixsystems.course.core;

/**
 * ENCAPSULATION - Java 17
 * Encapsulation bundles data and methods, and protects state using private
 * fields plus controlled public methods.
 * Run: javac Encapsulation.java && java Encapsulation
 */
public class Encapsulation {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("A-1001", "Riya", 1000.00);

        System.out.println("Account holder: " + account.getHolderName());
        System.out.println("Opening balance: " + account.getBalance());

        account.deposit(500);
        account.withdraw(250);
        System.out.println("Current balance: " + account.getBalance());

        // Invalid operations are rejected by the class
        account.deposit(-100);
        account.withdraw(5000);
        account.setHolderName(" "); // rejected
        System.out.println("Final account: " + account);
    }
}

class BankAccount {
    private final String accountNumber; // immutable after construction
    private String holderName;
    private double balance;

    BankAccount(String accountNumber, String holderName, double openingBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number is required");
        }
        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Holder name is required");
        }
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    public void setHolderName(String holderName) {
        if (holderName == null || holderName.isBlank()) {
            System.out.println("Name was not changed: a valid name is required.");
            return;
        }
        this.holderName = holderName;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit rejected: amount must be positive.");
            return;
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Withdrawal rejected: invalid amount or insufficient funds.");
            return;
        }
        balance -= amount;
    }

    @Override
    public String toString() {
        return "BankAccount{accountNumber='" + accountNumber
                + "', holderName='" + holderName + "', balance=" + balance + "}";
    }
}
