package com.msbackendappbook.accountservice.mcp;

import com.msbackendappbook.accountservice.Domain.Account;
import com.msbackendappbook.accountservice.Domain.AccountTransaction;
import com.msbackendappbook.accountservice.dto.AccountDTO;
import com.msbackendappbook.accountservice.service.EbankService;
import org.springframework.ai.mcp.annotation.McpArg;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EbankMcpController {
    private EbankService ebankService;

    public EbankMcpController(EbankService ebankService) {
        this.ebankService = ebankService;
    }

    @McpTool(description = "Save new account")
    public Account saveNewAccount(@McpArg(description = "The account data to save") AccountDTO accountDTO) {
        return ebankService.saveNewAccount(accountDTO);
    }
    @McpTool(description = "Get Account by Id")
    public Account getAccountById(@McpArg(description = "The accountId") String id) {
        return ebankService.getAccountById(id);
    }
    @McpTool(description = "Get All Accounts")
    public List<Account> getAllAccount() {
        return ebankService.getAllAccount();
    }
    @McpTool(description = "Get All Customers accounts by customer Id")
    public List<Account> getAccountsByCustomerId(@McpArg(description = "The customer Id") Long customerId) {
        return ebankService.getAccountsByCustomerId(customerId);
    }

    @McpTool(description = "Save credit account by account Id and amount")
    public AccountTransaction creditAccount(@McpArg(description = "The account Id") String accountId, @McpArg(description = "The amount") double amount) {
        return ebankService.creditAccount(accountId, amount);
    }

    @McpTool(description = "Save debit account by accountId and amount")
    public AccountTransaction debitAccount(@McpArg(description = "The account Id") String accountId,@McpArg(description = "The amount") double amount) {
        return ebankService.debitAccount(accountId, amount);
    }

}
