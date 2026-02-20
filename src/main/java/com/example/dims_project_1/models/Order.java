package com.example.dims_project_1.models;

import java.time.LocalDate;

public class Order {
    private int customerId;
    private int productId;
    private LocalDate orderDate;
    private String city;
    private String status = "Pending";

    public Order() {
    }

    public Order(int customerId, int productId, LocalDate orderDate, String city, String status) {
        this.customerId = customerId;
        this.productId = productId;
        this.orderDate = orderDate;
        this.city = city;
        this.status = status;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
