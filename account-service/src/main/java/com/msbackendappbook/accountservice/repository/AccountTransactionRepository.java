package com.msbackendappbook.accountservice.repository;

import com.msbackendappbook.accountservice.Domain.AccountTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountTransactionRepository extends JpaRepository<AccountTransaction, Long> {
    List<AccountTransaction> findByAccountId(String id);
}
