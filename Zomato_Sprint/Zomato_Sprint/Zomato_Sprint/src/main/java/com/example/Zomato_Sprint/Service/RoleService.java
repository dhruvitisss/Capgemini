package com.example.Zomato_Sprint.Service;

import com.example.Zomato_Sprint.Entity.Role;
import com.example.Zomato_Sprint.Repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    @Autowired
    RoleRepository repo;

    public void create(Role role){
        repo.save(role);
    }
}
