package com.example.simspring;

import com.example.simspring.beans.Car1;
import com.example.simspring.beans.Engine;
import com.example.simspring.beans.Engine1;
import com.example.simspring.beans.Sim;
import com.example.simspring.config.AnnotationConfig;
import com.example.simspring.config.appConfig;
import com.example.simspring.model.Car;
import com.example.simspring.model.User;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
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
//-----------------------------------------------------------------------------------------------------------

        ApplicationContext ctx2 = new AnnotationConfigApplicationContext(appConfig.class);
        User user2 = ctx2.getBean(User.class);
        user2.setSim(jio);
        user2.setNumber("12345");
        user2.setAddress("Siradhon");
        System.out.println(user2);
//------------------------------------------------------------------------------------------------------
        //this is done by XML ApplicationContext
        System.out.println("\n\nBy using XML context");
        ApplicationContext ctx4 = new ClassPathXmlApplicationContext("ApplicationContext.xml");
        Engine engine = ctx4.getBean("engine", Engine.class);
        System.out.println(engine);


//------------------------------------------------------------------------------------------------------
        // By using Java Object creation
        System.out.println(" \n\nBy using Java Object creation");
        ApplicationContext ctx5 = new AnnotationConfigApplicationContext(appConfig.class);
        Car car = ctx5.getBean(Car.class);
        car.setEngine(engine);
        car.setColor("Green");
        car.setName("Farari");
        System.out.println(car);

//---------------------------------------------------------------------------------------------------------
        System.out.println(" \n\nBy using Annotation");
        ApplicationContext ctx6 = new AnnotationConfigApplicationContext(AnnotationConfig.class);
        Car1 car1 = ctx6.getBean(Car1.class);
        car1.carStart();

//        Engine1 engine1 = ctx6.getBean(Engine1.class);
//        engine1.engineStart();
    }
}
