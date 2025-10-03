package com.longbow.professor_service.webclientconfig;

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

    @Value("${admissionrecord.service.url}")
    private String admissionRecordUrl;

    @Bean(name = "studentWebClient")
    public WebClient studentWebClient() {
        return WebClient.builder()
                .baseUrl(studentUrl)
                .build();
    }

    @Bean(name = "subjectWebClient")
    public WebClient subjectWebClient() {
        return WebClient.builder()
                .baseUrl(subjectUrl)
                .build();
    }

    @Bean(name = "admissionRecordWebClient")
    public WebClient admissionRecordWebClient() {
        return WebClient.builder()
                .baseUrl(admissionRecordUrl)
                .build();
    }
	
	
	
	


}
