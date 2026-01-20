package com.studentservice.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false)
	private String studentFirstName;
	private String studentLastName;
	private String gender;
	private LocalDate dateOfBirth;
	private String grade;
    private LocalDate admissionDate;
    private String academicYear;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getStudentFirstName() {
		return studentFirstName;
	}
	public void setStudentFirstName(String studentFirstName) {
		this.studentFirstName = studentFirstName;
	}
	public String getStudentLastName() {
		return studentLastName;
	}
	public void setStudentLastName(String studentLastName) {
		this.studentLastName = studentLastName;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}
	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	
	public LocalDate getAdmissionDate() {
		return admissionDate;
	}
	public void setAdmissionDate(LocalDate admissionDate) {
		this.admissionDate = admissionDate;
	}
	public String getAcademicYear() {
		return academicYear;
	}
	public void setAcademicYear(String academicYear) {
		this.academicYear = academicYear;
	}
	
	public Student() {
		super();
	}
	public Student(Long id, String studentFirstName, String studentLastName, String gender, LocalDate dateOfBirth,
			String grade, LocalDate admissionDate, String academicYear) {
		super();
		this.id = id;
		this.studentFirstName = studentFirstName;
		this.studentLastName = studentLastName;
		this.gender = gender;
		this.dateOfBirth = dateOfBirth;
		this.grade = grade;
		
		this.admissionDate = admissionDate;
		this.academicYear = academicYear;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", studentFirstName=" + studentFirstName + ", studentLastName=" + studentLastName
				+ ", gender=" + gender + ", dateOfBirth=" + dateOfBirth + ", grade=" + grade  + ", admissionDate=" + admissionDate + ", academicYear=" + academicYear + "]";
	}
    
    
    
 

}
