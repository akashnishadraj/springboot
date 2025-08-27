package com.nishadraj;

import com.nishadraj.model.Laptop;
import com.nishadraj.service.LaptopService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootDemoApplication {
    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(SpringBootDemoApplication.class, args);

        LaptopService service = context.getBean(LaptopService.class);

        Laptop laptop= context.getBean(Laptop.class);

        laptop.compile();
        service.add(laptop);

        System.out.println("Hello world inside SpringBootApplication!");
    }
}