package com.example.Zomato_Sprint.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

//@Data
@Entity
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int order_id;

    private String customer_Name;
    private String item_Name;
    @ManyToOne
    @JoinColumn(name="menuItem_Id")
    private MenuItem menu;

    @ManyToOne
    @JoinColumn(name="customer_Id")
    private Customer cust;

    private LocalDateTime time;

    private int quantity_Ordered;

    public int getQuantity_Ordered() {
        return quantity_Ordered;
    }

    public void setQuantity_Ordered(int quantity_Ordered) {
        this.quantity_Ordered = quantity_Ordered;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public String getItem_Name() {
        return item_Name;
    }

    public void setItem_Name(String item_Name) {
        this.item_Name = item_Name;
    }

    public String getCustomer_Name() {
        return customer_Name;
    }

    public void setCustomer_Name(String customer_Name) {
        this.customer_Name = customer_Name;
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public MenuItem getMenu() {
        return menu;
    }

    public void setMenu(MenuItem menu) {
        this.menu = menu;
    }

    public Customer getCust() {
        return cust;
    }

    public void setCust(Customer cust) {
        this.cust = cust;
    }

    @Override
    public String toString() {
        return "Orders{" +
                "order_id=" + order_id +
                ", customer_Name='" + customer_Name + '\'' +
                ", item_Name='" + item_Name + '\'' +
                ", menu=" + menu +
                ", cust=" + cust +
                ", time=" + time +
                ", quantity_Ordered=" + quantity_Ordered +
                '}';
    }
}
