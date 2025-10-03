package com.example.studentservice2.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import com.example.studentservice2.model.Student;
import com.example.studentservice2.repository.StudentRepository;

@Service
public class StudentService {
	  private final StudentRepository studentRepository;
	    private final WebClient.Builder webClientBuilder;

	    public StudentService(StudentRepository studentRepository, WebClient.Builder webClientBuilder) {
	        this.studentRepository = studentRepository;
	        this.webClientBuilder = webClientBuilder;
	    }
public List<Student> getAllStudents()
{ return studentRepository.findAll();

}
public Student getStudentById(Long id) {
return studentRepository.findById(id).orElse(null)	;
}
public Student saveStudent(Student student) {
	return studentRepository.save(student);
}
public void deleteStudent(Long id) {
	studentRepository.deleteById(id);
}
//  New Reactive Method to call Course Service
public Mono<Object> getCourseDetailsReactive(Long courseId) {
    return webClientBuilder.build()
            .get()
            .uri("http://localhost:9091/courses/" + courseId)
            .retrieve()
            .bodyToMono(Object.class); // keep Course DTO here if you have it
}

}