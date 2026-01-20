package com.studentservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentservice.model.Student;
import com.studentservice.repository.StudentRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository studentRepository;
	

	@Transactional
    public void saveWithError(Student student) {
        studentRepository.save(student);
        //throw new RuntimeException("Forcing rollback");
    }


	public List<Student> getAllStudents() {
				return studentRepository.findAll();
	}
	
	public Student getStudentBuId(Long id) {
		return studentRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Student not found with id " + id));
	}

}
