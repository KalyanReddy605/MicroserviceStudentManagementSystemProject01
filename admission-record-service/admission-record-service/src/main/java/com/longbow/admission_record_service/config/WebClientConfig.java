package com.longbow.admission_record_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
	
	@Value("${student.service.url}")
    private String studentUrl;

    @Value("${subject.service.url}")
    private String subjectUrl;

    @Value("${professor.service.url}")
    private String professorUrl;

    

    @Bean
    public WebClient studentWebClient() {
        return WebClient.builder()
                .baseUrl(studentUrl)
                .build();
    }

    @Bean
    public WebClient subjectWebClient() {
        return WebClient.builder()
                .baseUrl(subjectUrl)
                .build();
    }

    @Bean
    public WebClient professorWebClient() {
        return WebClient.builder()
                .baseUrl(professorUrl)
                .build();
    }

  
}
