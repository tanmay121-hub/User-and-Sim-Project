package com.example.simspring.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car1 {
    private Engine1 engine1;
    @Autowired
    public Car1(Engine1 engine1){
        this.engine1 = engine1;
        this.engine1.engineStart();
    }
    public void carStart(){
        System.out.println("car started :");
    }
}
