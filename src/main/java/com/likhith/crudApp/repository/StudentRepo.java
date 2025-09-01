package com.likhith.crudApp.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.likhith.crudApp.entity.StudentEntity;

@Repository
public interface StudentRepo extends JpaRepository<StudentEntity, UUID>{
	
}
