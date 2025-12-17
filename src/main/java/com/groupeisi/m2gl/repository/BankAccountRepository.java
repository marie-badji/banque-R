package com.groupeisi.m2gl.repository;

import com.groupeisi.m2gl.domain.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount, String> {}
