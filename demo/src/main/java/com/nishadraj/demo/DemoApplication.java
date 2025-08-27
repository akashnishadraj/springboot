package com.nishadraj.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(DemoApplication.class, args);



		Alien obj= context.getBean(Alien.class);
		obj.setsName("Rahul");
		obj.setRollNo(10);
		obj.code();
		System.out.println("Name: "+ obj.sName + ", Roll No: " + obj.rollNo);

	}

}
