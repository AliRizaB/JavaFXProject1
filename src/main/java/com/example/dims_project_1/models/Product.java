package com.example.dims_project_1.models;

public class Product {
    private int id;
    private String name;
    private String supplier;
    private float price = 0;

    public Product() {
    }

    public Product(int id, String name, String supplier, float price) {
        this.id = id;
        this.name = name;
        this.supplier = supplier;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSupplier() {
        return supplier;
    }

    public float getPrice() {
        return price;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public void setPrice(float price) {
        this.price = price;
    }
}
