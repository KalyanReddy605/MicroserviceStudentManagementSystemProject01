package com.longbow.professor_service.model;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Professor {
	
	@Id
	private long id;
	private String title;
	@ElementCollection
	private List<Long> subjectIds;
	@ElementCollection
	private List<Long> studentIds;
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
	public List<Long> getSubjectIds() {
		return subjectIds;
	}
	public void setSubjectIds(List<Long> subjectIds) {
		this.subjectIds = subjectIds;
	}
	public List<Long> getStudentIds() {
		return studentIds;
	}
	public void setStudentIds(List<Long> studentIds) {
		this.studentIds = studentIds;
	}
	public Professor(long id, String title, List<Long> subjectIds, List<Long> studentIds) {
		super();
		this.id = id;
		this.title = title;
		this.subjectIds = subjectIds;
		this.studentIds = studentIds;
	}
	public Professor() {
		super();
	}
	
	
	
	
}

