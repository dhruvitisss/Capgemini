package com.example.Zomato_Sprint.Controller;

import com.example.Zomato_Sprint.Entity.Role;
import com.example.Zomato_Sprint.Service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/roles")
@RestController
public class RoleController {

    @Autowired
    RoleService service;

    @PostMapping("/createRole")
    public ResponseEntity<String> create(@RequestBody Role role){
        System.out.println(role);
        service.create(role);
        return ResponseEntity.ok("Role created successfully");
    }
}
