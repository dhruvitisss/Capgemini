package com.example.Zomato_Sprint.Service;

import com.example.Zomato_Sprint.Entity.Customer;
import com.example.Zomato_Sprint.Entity.User;
import com.example.Zomato_Sprint.Exception.ResourceNotFoundException;
import com.example.Zomato_Sprint.Repository.CustomerRepository;
import com.example.Zomato_Sprint.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository repo;

    @Autowired
    UserRepository userRepo;

    public void create(Customer cust){
        User user = userRepo.findById(cust.getUser().getId()).
                orElseThrow(() -> new ResourceNotFoundException("User does not exist"));

        if(!user.getRole().getName().equals("Customer")){
            throw new ResourceNotFoundException("User is having admin role");
        }

        cust.setName(user.getName());

        repo.save(cust);
    }
}
