package com.longbow.professor_service.serviceclient;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.longbow.professor_service.dto.SubjectDTO;

@Component
public class SubjectClient {
    @Autowired
    @Qualifier("subjectWebClient")
    private WebClient subjectWebClient;

    // Get subject by ID
    public SubjectDTO getSubjectById(Long id) {
        return subjectWebClient.get()
                .uri("/{id}", id)
                .retrieve()
                .bodyToMono(SubjectDTO.class)
                .block();
    }

    // Get multiple subjects by IDs
    public List<SubjectDTO> getSubjectsByIds(List<Long> ids) {
        return ids.stream()
                .map(this::getSubjectById)
                .toList();
    }
}