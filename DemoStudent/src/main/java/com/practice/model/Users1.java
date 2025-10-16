package com.practice.model;

import jakarta.persistence.*;

@Entity
public class Users1 {

    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int roll;

    @Column
    private String name;
    @Column
    private  String city;

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
