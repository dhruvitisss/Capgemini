package com.example.Zomato_Sprint.Service;

import com.example.Zomato_Sprint.Entity.Restaurant;
import com.example.Zomato_Sprint.Entity.User;
import com.example.Zomato_Sprint.Exception.NoAuthority;
import com.example.Zomato_Sprint.Exception.ResourceNotFoundException;
import com.example.Zomato_Sprint.Repository.RestaurantRepository;
import com.example.Zomato_Sprint.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {

    @Autowired
    RestaurantRepository repo;
    @Autowired
    UserRepository userRepo;
    public void add(Restaurant rest,int userId){
        User user = userRepo.findById(userId).get();

        if (!user.getRole().getName().equals("ADMIN")) {
            throw new NoAuthority("Only ADMIN can add restaurant");
        }
        repo.save(rest);
    }

    public List<Restaurant> viewAll() {
        List<Restaurant> list = repo.findAll();
        if(list.isEmpty()){
            throw new ResourceNotFoundException("No restaurants!!!!");
        }
        return list;
    }

    public void delete(int restId, int userId) {
        User user = userRepo.findById(userId).get();

        if (!user.getRole().getName().equals("ADMIN")) {
            throw new NoAuthority("Only ADMIN can add restaurant");
        }
       repo.findById(restId).
                orElseThrow(()->new ResourceNotFoundException("Restaurant not found"));

       repo.deleteById(restId);
    }
}
