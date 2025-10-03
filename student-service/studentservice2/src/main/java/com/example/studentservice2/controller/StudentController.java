package com.example.studentservice2.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import com.example.studentservice2.model.Student;
import com.example.studentservice2.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
private final StudentService studentService;
public StudentController(StudentService studentSrevice) {
	this.studentService = studentSrevice;
}
@GetMapping
public List<Student> getAllStudents()
{
	return studentService.getAllStudents();
}
@GetMapping("/{id}")

	public Student getStudentById(@PathVariable Long id) {
	return studentService.getStudentById(id);
}

@PostMapping
public Student saveStudent(@RequestBody Student student) {
	return studentService.saveStudent(student);
	
}
@DeleteMapping("/{id}")
public String deleteStudent(@PathVariable Long id) {
	studentService.deleteStudent(id);
	return"Student Deleted Sucessfully!";
}

@GetMapping("/course-reactive/{courseId}")
public Mono<Object> getCourseDetailsReactive(@PathVariable Long courseId) {
    return studentService.getCourseDetailsReactive(courseId);
}


}
