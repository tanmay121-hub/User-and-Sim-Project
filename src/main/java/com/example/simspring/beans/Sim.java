package com.example.simspring.beans;

public class Sim {
    private String name;
    private int number;

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public Sim(String name, int number) {
        this.name = name;
        this.number = number;
    }
    public Sim(){

    }

    public void Calling(){
        System.out.println("Calling from "+name);
        System.out.println("Calling for "+number);
    }

    @Override
    public String toString() {
        return "Sim{" +
                "name='" + name + '\'' +
                ", number=" + number +
                '}';
    }
}
