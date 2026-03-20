package com.example.Zomato_Sprint.Repository;

import com.example.Zomato_Sprint.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {
}
