package com.ram.orm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ram.orm.model.Instructor;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor,Integer>{
    
}