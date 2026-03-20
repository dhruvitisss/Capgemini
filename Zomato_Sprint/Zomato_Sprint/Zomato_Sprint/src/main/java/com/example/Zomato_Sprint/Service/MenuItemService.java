package com.example.Zomato_Sprint.Service;

import com.example.Zomato_Sprint.Entity.MenuItem;
import com.example.Zomato_Sprint.Entity.Restaurant;
import com.example.Zomato_Sprint.Exception.ResourceNotFoundException;
import com.example.Zomato_Sprint.Repository.MenuItemRepository;
import com.example.Zomato_Sprint.Repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class MenuItemService {

    @Autowired
    MenuItemRepository repo;

    @Autowired
    RestaurantRepository restRepo;

    public void addItem(MenuItem item) {

       restRepo.findById(item.getRest().getRest_Id()).
                orElseThrow(()->new ResourceNotFoundException("Restaurant not found"));

        repo.save(item);
    }

    public List<MenuItem> viewAll() {
        List<MenuItem> menu = repo.findAll();
        if(menu.isEmpty()){
            throw new ResourceNotFoundException("Menu is empty");
        }
        return menu;
    }

    public void delete(int itemId){
         repo.findById(itemId).
                 orElseThrow(()->new ResourceNotFoundException("Menu item not found"));

         repo.deleteById(itemId);
    }
}
