package com.example.Zomato_Sprint.Repository;

import com.example.Zomato_Sprint.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {
}
