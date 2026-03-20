package com.example.Zomato_Sprint.Service;

import com.example.Zomato_Sprint.DTO.OrdersDTO;
import com.example.Zomato_Sprint.Entity.Customer;
import com.example.Zomato_Sprint.Entity.MenuItem;
import com.example.Zomato_Sprint.Entity.Orders;
import com.example.Zomato_Sprint.Exception.ResourceNotFoundException;
import com.example.Zomato_Sprint.Repository.CustomerRepository;
import com.example.Zomato_Sprint.Repository.MenuItemRepository;
import com.example.Zomato_Sprint.Repository.OrdersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrdersService {

    @Autowired
    OrdersRepository repo;

    @Autowired
    CustomerRepository custRepo;

    @Autowired
    MenuItemRepository menuRepo;

    public OrdersDTO convertToDTO(Orders order){
        OrdersDTO ordersDTO = new OrdersDTO();

        ordersDTO.setOrderId(order.getOrder_id());
        ordersDTO.setCustomerName(order.getCustomer_Name());
        ordersDTO.setItem(order.getItem_Name());
        ordersDTO.setTime(order.getTime());

        return ordersDTO;
    }
    public void orderItem(Orders order){

        Customer cust = custRepo.findById(order.getCust().getCustomer_Id()).
                orElseThrow(()->new ResourceNotFoundException("Customer not found"));

        MenuItem item = menuRepo.findById(order.getMenu().getId()).
                orElseThrow(()->new ResourceNotFoundException("Menu item not found"));

        order.setCustomer_Name(cust.getName());
        order.setItem_Name(item.getName());
        order.setTime(LocalDateTime.now());

        if(item.getQuantity()<order.getQuantity_Ordered()){
            throw new ResourceNotFoundException("Out of stock");
        }

        repo.save(order);
    }

    public void deleteOrder(int orderId,int customerId){
        Customer cust = custRepo.findById(customerId).orElseThrow();
        Orders order = repo.findById(orderId).orElseThrow();

        if(order.getCust().getCustomer_Id()!=cust.getCustomer_Id()){
            throw new ResourceNotFoundException("Customer cannot delete others order");
        }
        repo.deleteById(orderId);
    }

    public List<OrdersDTO> orderHistory(int customerId) {
        List<Orders> list = repo.findAll()
                .stream()
                .filter(c->c.getCust().getCustomer_Id()==customerId)
                .toList();

        if(list.isEmpty()){
            throw new ResourceNotFoundException("No orders placed by customer");
        }

        List<OrdersDTO> dtoList = new ArrayList<>();

        for(Orders order:list){
            dtoList.add(convertToDTO(order));
        }

        return dtoList;
    }
}
