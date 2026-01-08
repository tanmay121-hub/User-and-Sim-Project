package com.example.simspring.beans;

import org.springframework.stereotype.Component;

@Component
public class Car1 {
    private Engine1 engine1;
    public void carStart(){
        System.out.println("car started :");
    }
}
