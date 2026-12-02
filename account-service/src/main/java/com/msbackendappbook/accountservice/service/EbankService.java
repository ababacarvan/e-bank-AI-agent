package com.msbackendappbook.accountservice.service;

import com.msbackendappbook.accountservice.Domain.Account;
import com.msbackendappbook.accountservice.Domain.AccountStatus;
import com.msbackendappbook.accountservice.Domain.AccountTransaction;
import com.msbackendappbook.accountservice.Domain.TransactionType;
import com.msbackendappbook.accountservice.dto.AccountDTO;
import com.msbackendappbook.accountservice.exceptions.AccountNotFoundException;
import com.msbackendappbook.accountservice.exceptions.NegativeBalanceException;
import com.msbackendappbook.accountservice.repository.AccountRepository;
import com.msbackendappbook.accountservice.repository.AccountTransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class EbankService {
    private AccountRepository accountRepository;
    private AccountTransactionRepository transactionRepository;

    public EbankService(AccountRepository accountRepository, AccountTransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }
    @Transactional
    public Account saveNewAccount(AccountDTO accountDTO){
        if (accountDTO.getBalance() <0) throw
                new NegativeBalanceException("Le solde doit etre positif !!!!");
        Account account = Account.builder()
                .id(UUID.randomUUID().toString())
                .balance(accountDTO.getBalance())
                .status(AccountStatus.CREATE)
                .type(accountDTO.getType())
                .currency(accountDTO.getCurrency())
                .customerId(accountDTO.getCustomerId())
                .createdAt(LocalDateTime.now())
                .build();
        Account savedAccount = accountRepository.save(account);
        AccountTransaction transaction = AccountTransaction.builder()
                .dateTime(LocalDateTime.now())
                .account(savedAccount)
                .type(TransactionType.CREDIT)
                .amount(account.getBalance())
                .build();

        transactionRepository.save(transaction);
        return savedAccount;
    }
    public Account getAccountById(String id){
        return accountRepository.findById(id).orElseThrow(()->new AccountNotFoundException("Account not found with id: "+id));
    }
    public List<Account> getAllAccount(){
        return accountRepository.findAll();
    }
    public List<Account> getAccountsByCustomerId(Long customerId){
        return accountRepository.findByCustomerId(customerId);
    }
    @Transactional
    public AccountTransaction creditAccount(String accountId, double amount){
        Account creditAccount = getAccountById(accountId);
        if(amount < 0) throw
            new NegativeBalanceException("Amount not be negative !!!!");
        creditAccount.setBalance(creditAccount.getBalance() + amount);
        Account updatedAccount = accountRepository.save(creditAccount);

        AccountTransaction transaction = AccountTransaction.builder()
                .dateTime(LocalDateTime.now())
                .account(updatedAccount)
                .type(TransactionType.CREDIT)
                .amount(amount)
                .build();

        return transactionRepository.save(transaction);

    }
    @Transactional
    public AccountTransaction debitAccount (String accountId, double amount){
        Account debitAccount = getAccountById(accountId);
        if(amount < 0) throw
            new NegativeBalanceException("Negative amount not be supported !!!!");
        if(amount > debitAccount.getBalance()) throw
            new RuntimeException("Balance not sufficient");
        debitAccount.setBalance(debitAccount.getBalance() - amount);
        accountRepository.save(debitAccount);

        AccountTransaction transaction = AccountTransaction.builder()
                .dateTime(LocalDateTime.now())
                .account(debitAccount)
                .type(TransactionType.DEBIT)
                .amount(amount)
                .build();

        return transactionRepository.save(transaction);
    }
}
