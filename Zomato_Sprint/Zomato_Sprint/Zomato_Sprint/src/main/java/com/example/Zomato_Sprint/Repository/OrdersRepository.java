package com.example.Zomato_Sprint.Repository;

import com.example.Zomato_Sprint.Entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdersRepository extends JpaRepository<Orders,Integer> {
}
