package com.infy.StudentManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infy.StudentManagementSystem.entity.Student;
import com.infy.StudentManagementSystem.repository.StudentRepository;
@Service
public class ServiceImpl implements StudentService {
	@Autowired
	
	 private StudentRepository studentRepository;

	@Override
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return studentRepository.findAll();
	}

	@Override
	public void saveStudent(Student student) {
		 studentRepository.save(student);
		// TODO Auto-generated method stub
		
	}
	

}
