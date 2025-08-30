package com.likhith.crudApp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.likhith.crudApp.entity.StudentEntity;
import com.likhith.crudApp.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class StudentController {
	
	@Autowired
	StudentService studentService;
	
	@GetMapping("/show-student/{id}")
	public StudentEntity findStudentbyId(@PathVariable int id) {
		Optional<StudentEntity> student = studentService.findStudentbyId(id);
		return student;
	}
	
	
	@GetMapping("/show-students")
	public List<StudentEntity> showStudents() {
		return studentService.showStudents();
	}
	
	
	@PostMapping("/add-student")
	public StudentEntity addStudent(@RequestBody StudentEntity student) {
		return studentService.addStudent(student);
	}
	
}
