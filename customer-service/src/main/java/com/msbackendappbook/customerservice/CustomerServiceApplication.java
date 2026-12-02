package com.msbackendappbook.customerservice;

import com.msbackendappbook.customerservice.model.dto.CustomerDTO;
import com.msbackendappbook.customerservice.service.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerService customerService){
        return args -> {
            List<CustomerDTO> dtoList = List.of(
                    new CustomerDTO("Ababacar", "GADIAGA", "ababacar@gmail.com", "Dakar","77 000 00 00"),
                    new CustomerDTO("Fatou", "FAYE", "fatou@gmail.com", "THIES","77 000 00 01"),
                    new CustomerDTO("Moussa", "DIOP", "moussa@gmail.com", "Dakar","77 111 11 11")
            );

            for (CustomerDTO dto : dtoList) {
                customerService.saveNewCustomer(dto);
            }
        };
    }

}
