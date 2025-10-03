package com.example.studentservice2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentservice2.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{

}
