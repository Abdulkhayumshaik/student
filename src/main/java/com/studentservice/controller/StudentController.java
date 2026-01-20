package com.studentservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentservice.model.Student;
import com.studentservice.service.StudentService;

@RestController
@RequestMapping("/api")
public class StudentController {
	
	@Autowired
	public StudentService stuentService;
	
	@GetMapping("/studenthello")
	public String studentHello() {
		return "hello";
		
	}
	
	
	@PostMapping("/test-transaction")
	public void testTransaction(@RequestBody Student student) {
		stuentService.saveWithError(student);
	}
	
	@GetMapping("/student")
	public List<Student> getAllStudents(Student student){
		return stuentService.getAllStudents();

	}

	

}
