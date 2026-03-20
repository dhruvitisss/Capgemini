package com.example.Zomato_Sprint.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

//@Data
@Entity
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rest_Id;

    private String name;
    private String address;

    public int getRest_Id() {
        return rest_Id;
    }

    public void setRest_Id(int rest_Id) {
        this.rest_Id = rest_Id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "rest_Id=" + rest_Id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
