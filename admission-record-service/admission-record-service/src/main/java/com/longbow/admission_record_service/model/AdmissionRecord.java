package com.longbow.admission_record_service.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class AdmissionRecord {
	@Id
	private long id;
	private int fees;
	private int studentIds;
	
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
	public int getStudentId() {
		return studentIds;
	}
	public void setStudentId(int studentId) {
		this.studentIds = studentId;
	}
	public AdmissionRecord(long id, int fees, int studentId) {
		super();
		this.id = id;
		this.fees = fees;
		this.studentIds = studentId;
	}
	public AdmissionRecord() {
		super();
	}
	
}

