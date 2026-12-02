package com.msbackendappbook.customerservice.model.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class CustomerDTO {
    private String firstName;
    private String lastName;
    private String email;
    private String address;
    private String phone;
}
