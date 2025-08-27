package com.nishadraj.springdatajpaex.repo;

import com.nishadraj.springdatajpaex.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudentRepo extends JpaRepository<Student, Integer> {

    @Query("Select s from Student s where s.name= ?1")
    List<Student> findByName(String name);

}
