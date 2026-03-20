package com.example.Zomato_Sprint.Controller;

import com.example.Zomato_Sprint.Entity.User;
import com.example.Zomato_Sprint.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/users")
@RestController
public class UserController {

    @Autowired
    UserService service;

    @PostMapping("/create")
    public ResponseEntity<String> create(@RequestBody User user){
        service.create(user);
        return ResponseEntity.ok("User created Successfully");
    }
}
