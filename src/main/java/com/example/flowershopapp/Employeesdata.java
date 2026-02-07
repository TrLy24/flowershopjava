package com.example.flowershopapp;

import java.sql.Date;

public class Employeesdata {
    private String Identification;
    private String name;
    private Date date_of_birth;
    private String gender;
    private String phoneNumber;
    private String email;

    public Employeesdata(String Identification, String name, Date date_of_birth, String gender, String phoneNumber, String email){
        this.Identification = Identification;
        this.name= name;
        this.date_of_birth=date_of_birth;
        this.gender= gender;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getIdentification() {
        return Identification;
    }

    public String getName() {
        return name;
    }

    public Date getDate_of_birth() {
        return date_of_birth;
    }

    public String getGender() {
        return gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }
}
