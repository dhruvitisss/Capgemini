package com.example.Zomato_Sprint.Entity;

import jakarta.persistence.*;
import lombok.Data;

//@Data
@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int customer_Id;

    private String name;
    private String phNo;
    private String address;

    @OneToOne()
    @JoinColumn(name="user_id",unique = true)
    private User user;

    public int getCustomer_Id() {
        return customer_Id;
    }

    public void setCustomer_Id(int customer_Id) {
        this.customer_Id = customer_Id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhNo() {
        return phNo;
    }

    public void setPhNo(String phNo) {
        this.phNo = phNo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customer_Id=" + customer_Id +
                ", name='" + name + '\'' +
                ", phNo='" + phNo + '\'' +
                ", address='" + address + '\'' +
                ", user=" + user +
                '}';
    }
}
