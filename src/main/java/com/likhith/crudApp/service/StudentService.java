package com.likhith.crudApp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.likhith.crudApp.controller.StudentController;
import com.likhith.crudApp.entity.StudentEntity;
import com.likhith.crudApp.repository.StudentRepo;

@Service
public class StudentService {

	@Autowired
	StudentRepo studentRepo;

	public StudentEntity addStudent(StudentEntity student) {
		return studentRepo.save(student);
	}
	
	public List<StudentEntity> showStudents(){
		return studentRepo.findAll();
	}
	
	public Optional<StudentEntity> findStudentbyId(int id) {
		return studentRepo.findById(id);
	}
}
