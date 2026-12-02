package com.msbackendappbook.accountservice.rest;

import com.msbackendappbook.accountservice.Domain.Account;
import com.msbackendappbook.accountservice.Domain.AccountTransaction;
import com.msbackendappbook.accountservice.dto.AccountDTO;
import com.msbackendappbook.accountservice.service.EbankService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ebank")
public class EbankRestController {
    private EbankService ebankService;

    public EbankRestController(EbankService ebankService) {
        this.ebankService = ebankService;
    }

    @PostMapping("/save")
    public Account saveNewAccount(@RequestBody AccountDTO accountDTO) {
        return ebankService.saveNewAccount(accountDTO);
    }
    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable String id) {
        return ebankService.getAccountById(id);
    }
    @GetMapping
    public List<Account> getAllAccount() {
        return ebankService.getAllAccount();
    }
    @GetMapping("/accounts/{customerId}")
    public List<Account> getAccountsByCustumerId(@PathVariable Long customerId) {
        return ebankService.getAccountsByCustomerId(customerId);
    }

    @PostMapping("/credit")
    public AccountTransaction creditAccount(String accountId, double amount) {
        return ebankService.creditAccount(accountId, amount);
    }

    @PostMapping("/debit")
    public AccountTransaction debitAccount(String accountId, double amount) {
        return ebankService.debitAccount(accountId, amount);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity exceptionHandler(Exception exception){
        return ResponseEntity.internalServerError().body(Map.of("ErrorMessage", exception.getMessage()));
    }


}
