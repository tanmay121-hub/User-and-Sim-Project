package com.example.simspring.beans;

public class Engine {
    private String name;
    private String type;

    public Engine(String name, String type) {
        this.name = name;
        this.type = type;
    }
    public Engine(){} //empty const

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Engine{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
