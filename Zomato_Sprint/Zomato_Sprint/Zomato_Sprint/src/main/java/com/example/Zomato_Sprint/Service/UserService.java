package com.example.Zomato_Sprint.Service;

import com.example.Zomato_Sprint.Entity.Role;
import com.example.Zomato_Sprint.Entity.User;
import com.example.Zomato_Sprint.Exception.ResourceNotFoundException;
import com.example.Zomato_Sprint.Repository.RoleRepository;
import com.example.Zomato_Sprint.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository repo;

    @Autowired
    RoleRepository roleRepo;
    public void create(User user){
        Optional<Role> l = roleRepo.findById(user.getRole().getId());
        if(l.isEmpty()){
            throw new ResourceNotFoundException("No such role");
        }
        repo.save(user);
    }
}
