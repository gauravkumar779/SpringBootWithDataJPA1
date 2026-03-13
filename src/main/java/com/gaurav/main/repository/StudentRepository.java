package com.gaurav.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gaurav.main.entities.Student;

public interface StudentRepository extends JpaRepository<Student, Long> 
{

}
