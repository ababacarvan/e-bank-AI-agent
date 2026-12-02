package com.msbackendappbook.accountservice.dto;

import com.msbackendappbook.accountservice.Domain.AccountType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class AccountDTO {
    private double balance;
    private AccountType type;
    private String currency;
    private Long customerId;
}
