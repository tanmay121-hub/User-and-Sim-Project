package com.example.simspring.config;


import com.example.simspring.model.Car;
import com.example.simspring.model.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class appConfig {
    @Bean
    public User user(){
        return new User();
    }

    @Bean
    public Car car(){
        return new Car();
    }
}
