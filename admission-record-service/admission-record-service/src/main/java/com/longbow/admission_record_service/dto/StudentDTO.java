package com.longbow.admission_record_service.dto;

public class StudentDTO {
	private long id;
	private int fees;
	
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
	public StudentDTO(long id, int fees) {
		super();
		this.id = id;
		this.fees = fees;
	}
	public StudentDTO() {
		super();
	}
	
}
