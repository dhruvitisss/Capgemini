package com.example.Zomato_Sprint.Repository;

import com.example.Zomato_Sprint.Entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemRepository extends JpaRepository<MenuItem,Integer> {
}
