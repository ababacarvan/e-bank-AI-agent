package com.msbackendappbook.customerservice.mcp;

import com.msbackendappbook.customerservice.model.dto.CustomerDTO;
import com.msbackendappbook.customerservice.model.entity.Customer;
import com.msbackendappbook.customerservice.service.CustomerService;
import org.springframework.ai.mcp.annotation.McpArg;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class McpCustomerController {
    private CustomerService customerService;

    public McpCustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }
    @McpTool(description = "Save new customer")
    public Customer saveNewCustomer(@McpArg(description = "Information to save") CustomerDTO customerDTO) {
        return customerService.saveNewCustomer(customerDTO);
    }
    @McpTool(description = "Get customerId")
    public Customer getCustomerById(@McpArg(description = "Customer id") Long id) {
        return customerService.getCustomerById(id);
    }
    @McpTool(description = "Get all customers")
    public List<Customer> getAll() {
        return customerService.getAll();
    }

    @McpTool(description = "found customer by email")
    public Customer findByEmail(@McpArg(description = "Customer email") String email) {
        return customerService.findByEmail(email);
    }
    @McpTool(description = "Update customer by id")
    public Customer updateCustomer(@McpArg(description = "Customer id") Long id,@McpArg(description = "Information to update") CustomerDTO customerDTO) {
        return customerService.updateCustomer(id, customerDTO);
    }
}
