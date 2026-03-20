package com.example.Zomato_Sprint.Controller;

import com.example.Zomato_Sprint.Entity.MenuItem;
import com.example.Zomato_Sprint.Service.MenuItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/menu")
@RestController
public class MenuItemController {

    @Autowired
    MenuItemService service;

    @GetMapping("/viewAll")
    public List<MenuItem> viewAll(){
        return service.viewAll();
    }

    @PostMapping("/add")
    public ResponseEntity<String> addItem(@RequestBody MenuItem item){
        service.addItem(item);
        return ResponseEntity.ok("Item added successfully");
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> delete(@RequestParam int itemId){
        service.delete(itemId);
        return ResponseEntity.ok("Menu item with id:"+itemId+" deleted successfully");
    }
}
