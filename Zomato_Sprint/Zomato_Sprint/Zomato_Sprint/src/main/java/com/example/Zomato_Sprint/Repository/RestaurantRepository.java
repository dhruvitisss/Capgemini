package com.example.Zomato_Sprint.Repository;

import com.example.Zomato_Sprint.Entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepository extends JpaRepository<Restaurant,Integer> {
}
