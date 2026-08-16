package com.infy.StudentManagementSystem.service;

import java.util.List;

import com.infy.StudentManagementSystem.entity.Student;

public interface StudentService {
	public List<Student> getAllStudents();

	public void saveStudent(Student student);
	

}
