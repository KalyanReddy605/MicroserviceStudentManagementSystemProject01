package com.longbow.admission_record_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.longbow.admission_record_service.model.AdmissionRecord;

public interface AdmissionRecordRepository extends JpaRepository<AdmissionRecord, Long> {

}
