package com.example.Zomato_Sprint.Controller;

import com.example.Zomato_Sprint.DTO.OrdersDTO;
import com.example.Zomato_Sprint.Entity.Orders;
import com.example.Zomato_Sprint.Service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/orders")
@RestController
public class OrdersController {

    @Autowired
    OrdersService service;

    @GetMapping("/orderHistory")
    public List<OrdersDTO> orderHistory(@RequestParam int customerId){
        return service.orderHistory(customerId);
    }

    @PostMapping("/order")
    public ResponseEntity<String> orderItem(@RequestBody Orders order){
        service.orderItem(order);
        return ResponseEntity.ok("Order placed Successfully");
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> delete(@RequestParam int orderId,@RequestParam int customerId){
        service.deleteOrder(orderId,customerId);
        return ResponseEntity.ok("Order with id:"+orderId+" deleted successfully");
    }
}
