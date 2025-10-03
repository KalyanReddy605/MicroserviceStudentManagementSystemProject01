package com.longbow.professor_service.dto;

import java.util.List;

public class ProfessorResponseDTO {
	
	private long id;
	private String title;
	
	private List<SubjectDTO> subjects;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public List<SubjectDTO> getSubjects() {
		return subjects;
	}
	public void setSubjects(List<SubjectDTO> subjects) {
		this.subjects = subjects;
	}
	public ProfessorResponseDTO(long id, String title, List<SubjectDTO> subjects) {
		super();
		this.id = id;
		this.title = title;
		this.subjects = subjects;
	}
	
	public ProfessorResponseDTO() {
		super();
	}
	
	

}
