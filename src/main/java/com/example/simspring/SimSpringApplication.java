package com.example.simspring;

import com.example.simspring.beans.Sim;
import com.example.simspring.model.User;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SimSpringApplication {

    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("ApplicationContext.xml");
        Sim jio = ctx.getBean("jio",Sim.class);
        jio.Calling();
        Sim airtel = ctx.getBean("airtel",Sim.class);
        airtel.Calling();

        User user1 = new User("2333","Nagpur");
        user1.setSim(jio);
        System.out.println(user1);
    }
}
