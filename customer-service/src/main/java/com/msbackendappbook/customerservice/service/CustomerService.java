package com.msbackendappbook.customerservice.service;

import com.msbackendappbook.customerservice.exception.CustomerNotFoundException;
import com.msbackendappbook.customerservice.exception.EmailAllreadyExistException;
import com.msbackendappbook.customerservice.exception.PhoneAlreadyExistException;
import com.msbackendappbook.customerservice.model.dto.CustomerDTO;
import com.msbackendappbook.customerservice.model.entity.Customer;
import com.msbackendappbook.customerservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerService {
    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    @Transactional
    public Customer saveNewCustomer(CustomerDTO customerDTO){
        checkEmailExists(customerDTO.getEmail());
        checkPhoneExists(customerDTO.getPhone());
        Customer customer = Customer.builder()
                .email(customerDTO.getEmail())
                .phone(customerDTO.getPhone())
                .firstName(customerDTO.getFirstName())
                .lastName(customerDTO.getLastName())
                .address(customerDTO.getAddress())
                .build();

        Customer savedCustomer = customerRepository.save(customer);
        return savedCustomer;
    }
    public Customer getCustomerById(Long id){
        return customerRepository.findById(id).orElseThrow(()-> new CustomerNotFoundException("Customer not found"));
    }
    public List<Customer> getAll(){
        return customerRepository.findAll();
    }
    public void checkEmailExists(String email) {
        if (customerRepository.existsByEmail(email)) {
            throw new EmailAllreadyExistException("Email already exists: " + email);
        }
    }
    public void checkPhoneExists(String phone){
        if(customerRepository.existsByPhone(phone)){
            throw new PhoneAlreadyExistException("Phone already exists: " + phone);
        }
    }
    public Customer findByEmail(String email) {
        return customerRepository.findByEmail(email)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));
    }
    @Transactional
    public Customer updateCustomer(Long id, CustomerDTO customerDTO){
        Customer customer = getCustomerById(id);
        customer.setAddress(customerDTO.getAddress());
        customer.setEmail(customerDTO.getEmail());
        customer.setPhone(customerDTO.getPhone());
        customer.setFirstName(customerDTO.getFirstName());
        customer.setLastName(customerDTO.getLastName());

        Customer updatedCustomer = customerRepository.save(customer);
        return updatedCustomer;
    }
}
