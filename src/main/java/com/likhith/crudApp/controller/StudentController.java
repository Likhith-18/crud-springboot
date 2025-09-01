package com.likhith.crudApp.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.likhith.crudApp.entity.StudentEntity;
import com.likhith.crudApp.service.StudentService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
public class StudentController {
	
	@Autowired
	StudentService studentService;
	
	@GetMapping("/show-student/{id}")
	public StudentEntity findStudentbyId(@PathVariable UUID id) {
		return studentService.findStudentbyId(id);
	}
	
	@GetMapping("/show-students")
	public List<StudentEntity> showStudents() {
		return studentService.showStudents();
	}
	
	@PostMapping("/add-student")
	public StudentEntity addStudent(@RequestBody StudentEntity student) {
		return studentService.addStudent(student);
	}
	
	@PostMapping("/update-student/{id}")
	public StudentEntity updateStudent(@PathVariable UUID id,@RequestBody StudentEntity student) {
		return studentService.updateStudent(id,student);
	}	
	
	@DeleteMapping("/delete-student/{id}")
	public boolean deleteStudent(@PathVariable UUID id) {
		return studentService.deleteStudent(id);
	}
}
