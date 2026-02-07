package com.example.flowershopapp;
import java.sql.Date;

public class CustomerData {
    private int ID;
    private int customerID;
    private int flowerID;
    private String name;
    private int quantity;
    private double price;
    private Date date;



        public CustomerData(int ID, int customerID,int flowerID, String name, int quantity,double price, Date date){
            this.ID =ID;
            this.customerID = customerID;
            this.flowerID = flowerID;
            this.name=name;
            this.quantity=quantity;
            this.price=price;
            this.date = date;

        }

        public Integer getCustomerID(){
            return customerID;
        }

    public int getID() {
        return ID;
    }

    public int getFlowerID() {
        return flowerID;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public Date getDate(){
            return date;
        }


}
