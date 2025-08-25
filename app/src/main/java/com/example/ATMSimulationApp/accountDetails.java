package com.example.ATMSimulationApp;

public class accountDetails {
    private String accountName;
    private String accountNumber;
    private double balance;
    private StringBuilder transactionHistory;

    public accountDetails(String accountName, String accountNumber) {
        this.accountName = accountName;
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        this.transactionHistory = new StringBuilder();
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.append("Deposited KES ").append(amount).append("\n");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.append("Withdrew KES ").append(amount).append("\n");
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getTransactionHistory() {
        return transactionHistory.toString();
    }

    public String getAccountName() {
        return accountName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}