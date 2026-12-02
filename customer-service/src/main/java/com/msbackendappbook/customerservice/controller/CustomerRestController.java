package com.msbackendappbook.customerservice.controller;

import com.msbackendappbook.customerservice.model.dto.CustomerDTO;
import com.msbackendappbook.customerservice.model.entity.Customer;
import com.msbackendappbook.customerservice.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/customer")
public class CustomerRestController {
    private CustomerService customerService;

    public CustomerRestController(CustomerService customerService) {
        this.customerService = customerService;
    }
    @PostMapping
    public Customer saveNewCustomer(@RequestBody CustomerDTO customerDTO) {
        return customerService.saveNewCustomer(customerDTO);
    }
    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }
@GetMapping
    public List<Customer> getAll() {
        return customerService.getAll();
    }

@GetMapping("/email")
    public Customer findByEmail(String email) {
        return customerService.findByEmail(email);
    }
    @PutMapping("/update/{id}")
    public Customer updateCustomer(@PathVariable Long id,@RequestBody CustomerDTO customerDTO) {
        return customerService.updateCustomer(id, customerDTO);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity exceptionHandler(Exception exception){
        return ResponseEntity.internalServerError().body(Map.of("ErrorMessage", exception.getMessage()));
    }

}
