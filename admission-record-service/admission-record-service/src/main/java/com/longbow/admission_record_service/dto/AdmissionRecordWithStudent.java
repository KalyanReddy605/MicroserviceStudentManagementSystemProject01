package com.longbow.admission_record_service.dto;

public class AdmissionRecordWithStudent {
	
	private long id;
	private int fees;
	private StudentDTO student;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public int getFees() {
		return fees;
	}
	public void setFees(int fees) {
		this.fees = fees;
	}
	public StudentDTO getStudent() {
		return student;
	}
	public void setStudent(StudentDTO student) {
		this.student = student;
	}
	public AdmissionRecordWithStudent(long id, int fees, StudentDTO student) {
		super();
		this.id = id;
		this.fees = fees;
		this.student = student;
	}
	public AdmissionRecordWithStudent() {
		super();
	}
	
	

}
