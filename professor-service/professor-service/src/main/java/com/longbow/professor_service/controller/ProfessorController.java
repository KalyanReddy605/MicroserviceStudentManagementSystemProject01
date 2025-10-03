package com.longbow.professor_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.longbow.professor_service.dto.ProfessorResponseDTO;
import com.longbow.professor_service.dto.ProfessorResponseWithStudentDTO;
import com.longbow.professor_service.model.Professor;
import com.longbow.professor_service.service.ProfessorService;

@RestController
@RequestMapping("/api/professors")
public class ProfessorController {

	private final ProfessorService professorService;

	public ProfessorController(ProfessorService professorService) {
		this.professorService = professorService;
	}

	// Create Professor
	@PostMapping
	public Professor createProfessor(@RequestBody Professor professor) {
		return professorService.createProfessor(professor);
	}

	// Get All Professors
	@GetMapping
	public List<Professor> getAllProfessors() {
		return professorService.getAllProfessors();
	}

	// Get Professor by ID
	@GetMapping("/{id}")
	public Professor getProfessorById(@PathVariable Long id) {
		return professorService.getProfessorById(id);
	}

	// Delete Professor
	@DeleteMapping("/{id}")
	public void deleteProfessor(@PathVariable Long id) {
		professorService.deleteProfessor(id);
	}
	// ✅ Get professor details with subjects 
	@GetMapping("/{id}/subjects") 
	public ProfessorResponseDTO getProfessorWithSubjects(@PathVariable long id) { return
	 professorService.getProfessorWithSubjects(id); 
	} 
	 // ✅ Get professor details with students
	@GetMapping("/{id}/students") 
	public ProfessorResponseWithStudentDTO getProfessorWithStudents(@PathVariable long id) {
		return professorService.getProfessorWithStudent(id); 
		}
}