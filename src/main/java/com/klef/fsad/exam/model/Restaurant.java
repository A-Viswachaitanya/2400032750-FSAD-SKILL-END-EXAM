package com.klef.fsad.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "restaurant_table")
public class Restaurant {

    @Id
    @Column(nullable = false)
    private Long restaurantid;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String data;

    @Column(nullable = false)
    private String status;

    public Restaurant() {
    }

    public Restaurant(Long restaurantid, String name, String data, String status) {
        this.restaurantid = restaurantid;
        this.name = name;
        this.data = data;
        this.status = status;
    }

    public Long getRestaurantid() {
        return restaurantid;
    }

    public void setRestaurantid(Long restaurantid) {
        this.restaurantid = restaurantid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Restaurant [restaurantid=" + restaurantid + ", name=" + name + ", data=" + data + ", status=" + status + "]";
    }
}
