package com.longbow.professor_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.longbow.professor_service.model.Professor;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {

}
