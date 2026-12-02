package com.msbackendappbook.customerservice.graphql;

import com.msbackendappbook.customerservice.model.dto.CustomerDTO;
import com.msbackendappbook.customerservice.model.entity.Customer;
import com.msbackendappbook.customerservice.service.CustomerService;
import graphql.GraphQLError;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.GraphQlExceptionHandler;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class CustomerGraphqlService {
    private CustomerService customerService;

    public CustomerGraphqlService(CustomerService customerService) {
        this.customerService = customerService;
    }
    @QueryMapping
    public List<Customer> getAllCustomers(){
        return customerService.getAll();
    }
    @QueryMapping
    public Customer getCustomerById(@Argument Long id){
        return customerService.getCustomerById(id);
    }
    @MutationMapping
    public Customer saveNewCustomer(@Argument CustomerDTO customerDTO){
        return customerService.saveNewCustomer(customerDTO);
    }
    @GraphQlExceptionHandler
    public GraphQLError exceptionHandler(Exception exception){
        return GraphQLError.newError().message(exception.getMessage()).build();
    }
}
