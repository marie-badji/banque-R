package com.groupeisi.m2gl.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class BankAccount {

    @Id
    private String accountNumber;

    private double balance;

    private boolean active = true;

    private String walletIdLinked; // nullable => wallet non enrôlé

    // getters/setters

    public BankAccount() {}

    public BankAccount(String accountNumber, double balance, boolean active, String walletIdLinked) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.active = active;
        this.walletIdLinked = walletIdLinked;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getWalletIdLinked() {
        return walletIdLinked;
    }

    public void setWalletIdLinked(String walletIdLinked) {
        this.walletIdLinked = walletIdLinked;
    }
}
