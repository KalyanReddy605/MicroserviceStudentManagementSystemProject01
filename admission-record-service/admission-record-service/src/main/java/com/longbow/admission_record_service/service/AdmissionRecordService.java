package com.longbow.admission_record_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.longbow.admission_record_service.dto.AdmissionRecordWithStudent;
import com.longbow.admission_record_service.dto.StudentDTO;
import com.longbow.admission_record_service.model.AdmissionRecord;
import com.longbow.admission_record_service.repository.AdmissionRecordRepository;
import com.longbow.admission_record_service.serviceclient.StudentClient;

@Service
public class AdmissionRecordService {
	private final AdmissionRecordRepository admissionRecordRepository;

	public AdmissionRecordService(AdmissionRecordRepository admissionRecordRepository) {
		this.admissionRecordRepository = admissionRecordRepository;
	}
	@Autowired
	private StudentClient studentClient;

	public AdmissionRecord createAdmissionRecord(AdmissionRecord admissionRecord) {
		return admissionRecordRepository.save(admissionRecord);
	}

	public List<AdmissionRecord> getAllAdmissionRecords() {
		return admissionRecordRepository.findAll();
	}

	public AdmissionRecord getAdmissionRecordById(Long id) {
		return admissionRecordRepository.findById(id).get();			
	}

	public void deleteAdmissionRecord(Long id) {
		AdmissionRecord admissionRecord = getAdmissionRecordById(id);
		admissionRecordRepository.delete(admissionRecord);
	}
	public AdmissionRecordWithStudent getAdmissionWithStudent(long id) {
		AdmissionRecord admissionRecord = admissionRecordRepository.findById(id).get();
		StudentDTO studentById = studentClient.getStudentById(admissionRecord.getStudentId());
		AdmissionRecordWithStudent a = new AdmissionRecordWithStudent();
		a.setId(admissionRecord.getId());
		a.setFees(admissionRecord.getFees());
		studentById.setFees(admissionRecord.getFees());
		a.setStudent(studentById);
		return a;
	}
}
