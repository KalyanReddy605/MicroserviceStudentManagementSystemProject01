package com.longbow.professor_service.serviceclient;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.longbow.professor_service.dto.StudentDTO;

@Service
public class StudentClient {
	@Autowired
	@Qualifier("studentWebClient")
	private WebClient studentWebClient;
	
	public StudentDTO getStudentById(long id) {
		return studentWebClient.get()
				.uri("/{id}",id)
				.retrieve()
                .bodyToMono(StudentDTO.class)
                .block();
	}
	public List<StudentDTO> getStudentByIds(List<Long> ids){
		return ids.stream()
				.map(this::getStudentById)
				.toList();
	}

}
