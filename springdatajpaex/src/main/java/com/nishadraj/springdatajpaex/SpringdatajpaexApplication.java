package com.nishadraj.springdatajpaex;

import com.nishadraj.springdatajpaex.model.Student;
import com.nishadraj.springdatajpaex.repo.StudentRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringdatajpaexApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringdatajpaexApplication.class, args);

		ApplicationContext context= SpringApplication.run(SpringdatajpaexApplication.class,args);

		Student s1= context.getBean(Student.class);
		Student s2= context.getBean(Student.class);
		Student s3= context.getBean(Student.class);

		StudentRepo repo = context.getBean(StudentRepo.class);

//		s1.setRollNo(1);
//		s1.setName("Akash");
//		s1.setMarks(90);
//
//		s2.setRollNo(2);
//		s2.setName("Roman");
//		s2.setMarks(94);
//
//		s3.setRollNo(3);
//		s3.setName("Ruhana");
//		s3.setMarks(98);
//
//		repo.save(s1);
//		repo.save(s2);
//		repo.save(s3);

		//System.out.println(repo.findAll());
		System.out.println(repo.findByName("Akash"));
	}

}
