package com.example.buddycab.service;

import com.example.buddycab.Enum.Gender;
import com.example.buddycab.dto.request.CustomerRequest;
import com.example.buddycab.dto.response.CustomerResponse;
import com.example.buddycab.model.Customer;
import com.example.buddycab.repository.CustomerRepository;
import com.example.buddycab.transformers.CustomerTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.buddycab.exceptions.CustomerNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;

    public  CustomerResponse getCustomer(Integer customerId) {
        Optional<Customer> customer = customerRepository.findById(customerId);
        if(customer.isEmpty()){
            throw new CustomerNotFoundException("Customer Not Found");
        }
        Customer savedCustomer=customer.get();
        return CustomerTransformer.customerToCustomerResponse(savedCustomer);


    }

    public CustomerResponse addCustomer(CustomerRequest customerRequest) {
        //dto->entity
        Customer customer1=CustomerTransformer.customerRequestToCustomer(customerRequest);
        //save to db
         Customer savedCustomer=  customerRepository.save(customer1);
        //entity to dto

        return CustomerTransformer.customerToCustomerResponse(savedCustomer);


    }

    public List<CustomerResponse> getAllByGender(Gender gender) {
        List<Customer> customers=customerRepository.findByGender(gender);

        List<CustomerResponse> customerResponses=new ArrayList<>();
        for(Customer customer:customers){
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(customer));
        }


        return customerResponses;
    }

    public List<CustomerResponse> findByGenderAndAge(Gender gender, int age) {
        List<Customer> customer=customerRepository.findByGenderAndAge(gender,age);
        //entity->DTO conversion
        List<CustomerResponse> customerResponses=new ArrayList<>();
        for(Customer customer1:customer){
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(customer1));

        }

        return customerResponses;
    }

    public List<CustomerResponse> findByGenderAndAgeGreaterThan(Gender gender, int age) {
        List<Customer> customers=customerRepository.findByGenderAndAgeGreaterThan(gender,age);
        List<CustomerResponse> customerResponses=new ArrayList<>();
        for(Customer c:customers){
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(c));
        }


        return customerResponses;
    }

    public List<CustomerResponse> findBySql(String gender, int age) {
        List<Customer> customers=customerRepository.findBySql(gender,age);

        List<CustomerResponse> customerResponses=new ArrayList<>();
        for(Customer c:customers){
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(c));
        }
        return customerResponses;
    }
}
