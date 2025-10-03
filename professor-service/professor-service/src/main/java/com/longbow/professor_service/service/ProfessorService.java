package com.longbow.professor_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.longbow.professor_service.dto.ProfessorResponseDTO;
import com.longbow.professor_service.dto.ProfessorResponseWithStudentDTO;
import com.longbow.professor_service.dto.StudentDTO;
import com.longbow.professor_service.dto.SubjectDTO;
import com.longbow.professor_service.model.Professor;
import com.longbow.professor_service.repository.ProfessorRepository;
import com.longbow.professor_service.serviceclient.StudentClient;
import com.longbow.professor_service.serviceclient.SubjectClient;

@Service
public class ProfessorService {
	
	@Autowired
	SubjectClient subjectClient;
	@Autowired
	StudentClient studentClient;
	
	private final ProfessorRepository professorRepository;

	public ProfessorService(ProfessorRepository professorRepository) {
		this.professorRepository = professorRepository;
	}

	public Professor createProfessor(Professor professor) {
		return professorRepository.save(professor);
	}

	public List<Professor> getAllProfessors() {
		return professorRepository.findAll();
	}

	public Professor getProfessorById(Long id) {
		return professorRepository.findById(id).get();			
	}
	public void deleteProfessor(Long id) {
		Professor professor = getProfessorById(id);
		professorRepository.delete(professor);
	}
	
	
	public ProfessorResponseDTO getProfessorWithSubjects(long id) {
		Professor professor = professorRepository.findById(id).get();
		 List<SubjectDTO> subjectsByIds = subjectClient.getSubjectsByIds(professor.getSubjectIds());
		 ProfessorResponseDTO professorResponseDTO = new ProfessorResponseDTO();
		professorResponseDTO.setId(professor.getId());
		professorResponseDTO.setTitle(professor.getTitle());
		professorResponseDTO.setSubjects(subjectsByIds);
		return professorResponseDTO;
	}
	
	public ProfessorResponseWithStudentDTO getProfessorWithStudent(long id) {
		Professor professor = professorRepository.findById(id).get();
		   List<StudentDTO> studentByIds = studentClient.getStudentByIds(professor.getStudentIds());
		   ProfessorResponseWithStudentDTO p = new ProfessorResponseWithStudentDTO();
		   p.setId(professor.getId());
		   p.setTitle(professor.getTitle());
		   p.setStudents(studentByIds);
		   return p;
	}

	
	

}

