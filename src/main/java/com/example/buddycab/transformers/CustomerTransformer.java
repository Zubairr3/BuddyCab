package com.example.buddycab.transformers;

import com.example.buddycab.dto.request.CustomerRequest;
import com.example.buddycab.dto.response.CustomerResponse;
import com.example.buddycab.model.Customer;

public class CustomerTransformer {

    public static Customer customerRequestToCustomer(CustomerRequest customerRequest){
       return Customer.builder()
               .name(customerRequest.getName())
               .age(customerRequest.getAge())
               .email((customerRequest.getEmail()))
               .gender(customerRequest.getGender())
               .build();
    }

    public static CustomerResponse customerToCustomerResponse(Customer customer){
        return CustomerResponse.builder()
                .customerId(customer.getCustomerId())
                .name(customer.getName())
                .age(customer.getAge())
                .email(customer.getEmail())
                .build();
    }
}
