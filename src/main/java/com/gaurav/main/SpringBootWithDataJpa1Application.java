package com.gaurav.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.gaurav.main.entities.Student;
import com.gaurav.main.services.StudentService;
import com.gaurav.main.services.StudentServiceImpl;

@SpringBootApplication
public class SpringBootWithDataJpa1Application {

	public static void main(String[] args) 
	{
		ApplicationContext context = SpringApplication.run(SpringBootWithDataJpa1Application.class, args);
		
		StudentService stdService = context.getBean(StudentServiceImpl.class);
		
		Student std = new Student();
		std.setName("Amit feror");
		std.setRollno(102);
		std.setMarks(91.0f);
		
		boolean status = stdService.addStudentDetails(std);
		if(status)
		{
			System.out.println("Student inserted successfully");
		}
		else {
			System.out.println("Student not inserted due to some error");
		}
		
	 }
}