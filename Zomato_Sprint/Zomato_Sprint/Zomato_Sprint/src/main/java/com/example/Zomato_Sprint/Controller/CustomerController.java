package com.example.Zomato_Sprint.Controller;

import com.example.Zomato_Sprint.Entity.Customer;
import com.example.Zomato_Sprint.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/customers")
@RestController
public class CustomerController {

    @Autowired
    CustomerService service;

    @PostMapping("/create")
    public ResponseEntity<String> create(@RequestBody Customer cust){
        service.create(cust);
        return ResponseEntity.ok("Customer created Successfully");
    }
}
