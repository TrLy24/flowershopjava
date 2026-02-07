package com.example.flowershopapp;

import java.sql.Date;

public class FlowersData {
    private int flowerID;
    private String name;
    private String status;
    private double price;
    private String image;
    private int quantity;
    private int id;

    public FlowersData(int id,int flowerID, String name, String status,double price,String image, int quantity){
        this.flowerID = flowerID;
        this.name= name;
        this.price=price;
        this.status= status;
        this.id=id;
        this.image = image;
        this.quantity = quantity;
    }
    public FlowersData(int id,int flowerID,String name,double price,String image,int quantity){
        this.flowerID = flowerID;
        this.name= name;
        this.price=price;
        this.image=image;
        this.id=id;

        this.quantity=quantity;
    }

    public int getFlowerID() {
        return flowerID;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public double getPrice() {
        return price;
    }



    public String getImage() {
        return image;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getId() {
        return id;
    }
}
