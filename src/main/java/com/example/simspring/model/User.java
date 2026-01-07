package com.example.simspring.model;

import com.example.simspring.beans.Sim;

public class User {
    private String number;
    private String address;
    private Sim sim;

    public User() {}


    @Override
    public String toString() {
        return "User{" +
                "number='" + number + '\'' +
                ", address='" + address + '\'' +
                ", sim=" + sim +
                '}';
    }

    public User(String number, String address) {
        this.number = number;
        this.address = address;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setSim(Sim sim) {
        this.sim = sim;
    }
}
