package com.longbow.admission_record_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.longbow.admission_record_service.dto.AdmissionRecordWithStudent;
import com.longbow.admission_record_service.model.AdmissionRecord;
import com.longbow.admission_record_service.service.AdmissionRecordService;

@RestController
@RequestMapping("/api/admissionRecords")
public class AdmissionRecordController {

	private final AdmissionRecordService admissionRecordService;

	public AdmissionRecordController(AdmissionRecordService admissionRecordService) {
		this.admissionRecordService = admissionRecordService;
	}

	// Create AdmissionRecord
	@PostMapping
	public AdmissionRecord createAdmissionRecord(@RequestBody AdmissionRecord admissionRecord) {
		return admissionRecordService.createAdmissionRecord(admissionRecord);
	}

	// Get All AdmissionRecords
	@GetMapping
	public List<AdmissionRecord> getAllAdmissionRecords() {
		return admissionRecordService.getAllAdmissionRecords();
	}

	// Get AdmissionRecord by ID
	@GetMapping("/{id}")
	public AdmissionRecord getAdmissionRecordById(@PathVariable Long id) {
		return admissionRecordService.getAdmissionRecordById(id);
	}

	// Delete AdmissionRecord
	@DeleteMapping("/{id}")
	public void deleteAdmissionRecord(@PathVariable Long id) {
		admissionRecordService.deleteAdmissionRecord(id);
	}
	// ✅ Get admission record with student details
	@GetMapping("/{id}/student")
	public AdmissionRecordWithStudent getAdmissionWithStudent(@PathVariable long id) {
		return admissionRecordService.getAdmissionWithStudent(id);
	}
}
