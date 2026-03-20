package com.example.Zomato_Sprint.Controller;

import com.example.Zomato_Sprint.Entity.Restaurant;
import com.example.Zomato_Sprint.Service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/restaurants")
@RestController
public class RestaurantController {

    @Autowired
    RestaurantService service;

    @GetMapping("/viewAll")
    public List<Restaurant> viewAll(){
        return service.viewAll();
    }

    @PostMapping("/add")
    public ResponseEntity<String> add(@RequestBody Restaurant rest, @RequestParam int id){
        service.add(rest,id);
        return ResponseEntity.ok("Restaurant added");
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> delete(@RequestParam int restId, @RequestParam int userId){
        service.delete(restId, userId);
        return ResponseEntity.ok("Restaurant deleted successfully");
    }
}
