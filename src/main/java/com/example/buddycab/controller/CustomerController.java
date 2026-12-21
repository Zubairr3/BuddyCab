package com.example.buddycab.controller;

import com.example.buddycab.Enum.Gender;
import com.example.buddycab.dto.request.CustomerRequest;
import com.example.buddycab.dto.response.CustomerResponse;
import com.example.buddycab.model.Customer;
import com.example.buddycab.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {
     @Autowired
     CustomerService customerService;

    @PostMapping("/add")
    public CustomerResponse addCustomer(@RequestBody CustomerRequest customerRequest){
        return customerService.addCustomer(customerRequest);

    }
    @GetMapping("/get/customer-id/{id}")
    public CustomerResponse getCustomer(@PathVariable("id") Integer customerId){
        return customerService.getCustomer(customerId);
    }

    @GetMapping("/get/gender/{gender}")
    public List<CustomerResponse> getAllByGender(@PathVariable("gender") Gender gender){
        return customerService.getAllByGender(gender);
    }
    @GetMapping("/get")
    public List<CustomerResponse> findByGenderAndAge(@RequestParam("gender") Gender gender,
                                                     @RequestParam("age") int age){
        return  customerService.findByGenderAndAge(gender,age);
    }
    //HQL
    @GetMapping("/get-by-gender-age>")
    public List<CustomerResponse> findByGenderAndAgeGreaterThan(@RequestParam("gender") Gender gender,
                                                                @RequestParam("age") int age){
        return customerService.findByGenderAndAgeGreaterThan(gender,age);
    }
    //nativeSQL
    @GetMapping("/get-sql")  //use Gender as String not Enum because we communicating with sql where gender is stored as varchar string not enum
    public List<CustomerResponse> findBySql(@RequestParam("gender") String gender,
                                            @RequestParam("age") int age){
        return customerService.findBySql(gender,age);
    }




}
