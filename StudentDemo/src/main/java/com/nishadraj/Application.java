package com.nishadraj;

import com.nishadraj.model.Student;
import com.nishadraj.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class Application {
    public static void main(String[] args) {

        ApplicationContext context= SpringApplication.run(Application.class,args);
        Student s = context.getBean(Student.class);
        s.setRollNo(102);
        s.setName("Raman ka");
        s.setMarks(80);
        StudentService service= context.getBean(StudentService.class);

        service.addStudent(s);

        List <Student> students=service.getStudents();

        System.out.println(students);
    }
}