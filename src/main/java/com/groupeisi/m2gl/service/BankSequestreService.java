package com.groupeisi.m2gl.service;

import com.groupeisi.m2gl.domain.BankAccount;
import com.groupeisi.m2gl.repository.BankAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BankSequestreService {

    private BankAccountRepository repo;

    public BankSequestreService(BankAccountRepository repo) {
        this.repo = repo;
    }

    public boolean verifyBankAccount(String accountNumber) {
        return repo.findById(accountNumber).filter(BankAccount::isActive).isPresent();
    }

    public double getBankAccountBalance(String accountNumber) {
        BankAccount acc = repo.findById(accountNumber).orElseThrow(() -> new RuntimeException("Compte introuvable"));
        return acc.getBalance();
    }

    public boolean debitBankAccount(String accountNumber, double amount) {
        BankAccount acc = repo.findById(accountNumber).orElseThrow(() -> new RuntimeException("Compte introuvable"));
        if (acc.getBalance() < amount) return false;

        acc.setBalance(acc.getBalance() - amount);
        repo.save(acc);
        return true;
    }

    public void creditBankAccount(String accountNumber, double amount) {
        BankAccount acc = repo.findById(accountNumber).orElseThrow(() -> new RuntimeException("Compte introuvable"));
        acc.setBalance(acc.getBalance() + amount);
        repo.save(acc);
    }

    public boolean linkBankToWallet(String accountNumber, String walletId) {
        BankAccount acc = repo.findById(accountNumber).orElseThrow(() -> new RuntimeException("Compte introuvable"));
        acc.setWalletIdLinked(walletId);
        repo.save(acc);
        return true;
    }
}
