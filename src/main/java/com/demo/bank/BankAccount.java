package com.demo.bank;

public class BankAccount {

    private String accountNumber;
    private String owner;
    private double balance;
    private String type;
    private boolean blocked;

    public BankAccount(String accountNumber, String owner, double balance, String type) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = balance;
        this.type = type;
        this.blocked = false;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwner() { return owner; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public String getType() { return type; }

    public boolean isBlocked() { return blocked; }
    public void setBlocked(boolean blocked) { this.blocked = blocked; }
}
