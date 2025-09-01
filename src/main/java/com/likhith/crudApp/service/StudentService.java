package com.likhith.crudApp.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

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
	
	public StudentEntity findStudentbyId(UUID id) {
		return studentRepo.findById(id).orElse(null);
	}
	
	public StudentEntity updateStudent(UUID id,StudentEntity student) {
		StudentEntity newStudent = studentRepo.findById(id).orElse(null);
		if(newStudent!=null) {
			newStudent.setAge(student.getAge());
			newStudent.setName(student.getName());
			newStudent.setDept(student.getDept());
		}
		return studentRepo.save(newStudent);
	}
	
	public boolean deleteStudent(UUID id) {
		studentRepo.deleteById(id);
		return true;
	}
}
