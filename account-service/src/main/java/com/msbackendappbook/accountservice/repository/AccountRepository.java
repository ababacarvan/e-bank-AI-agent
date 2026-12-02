package com.msbackendappbook.accountservice.repository;

import com.msbackendappbook.accountservice.Domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, String> {
    List<Account> findByCustomerId(Long customerId);
}
