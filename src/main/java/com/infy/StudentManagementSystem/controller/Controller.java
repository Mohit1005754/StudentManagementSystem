package com.infy.StudentManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.infy.StudentManagementSystem.entity.Student;
import com.infy.StudentManagementSystem.service.StudentService;

@org.springframework.stereotype.Controller
public class Controller {
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/home")
	public String home() {
		return "home"; // view page html file -> hom.html
	}
	@GetMapping("/students")
	public String getAllStudents(Model model) {
		//model.addAttribute("students", studentService.getAllStudents());
		 List<Student> list = studentService.getAllStudents();
		 model.addAttribute("students", list);
		 model.addAttribute("student", new Student());  // required for form
		return "students"; //view
		
	}
	@GetMapping("/addStudent")
	public String showAddStudentPage(Model model) {
	    model.addAttribute("student", new Student());
	    return "create-student";
	}
	@PostMapping("/saveStudent")
	public String saveStudent(@ModelAttribute Student student) {
	    studentService.saveStudent(student);
	    return "redirect:/students";
	}

}
