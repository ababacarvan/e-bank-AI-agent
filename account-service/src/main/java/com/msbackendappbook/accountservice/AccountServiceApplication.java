package com.msbackendappbook.accountservice;

import com.msbackendappbook.accountservice.Domain.AccountType;
import com.msbackendappbook.accountservice.dto.AccountDTO;
import com.msbackendappbook.accountservice.service.EbankService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@SpringBootApplication
public class AccountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(EbankService ebankService){
        return args -> {
            List<AccountDTO> dtoList = List.of(
                    new AccountDTO(1548.0, AccountType.SAVING_ACCOUNT,  "F CFA", 111L),
                    new AccountDTO(   0.0, AccountType.CURRENT_ACCOUNT, "MAD", 215L),
                    new AccountDTO( 651.0, AccountType.SAVING_ACCOUNT,  "EURO", 111L)
            );

            for (AccountDTO dto : dtoList) {
                ebankService.saveNewAccount(dto);
            }
        };
    }

}
