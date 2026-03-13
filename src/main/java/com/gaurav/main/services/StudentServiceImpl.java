package com.gaurav.main.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gaurav.main.entities.Student;
import com.gaurav.main.repository.StudentRepository;

@Service
public class StudentServiceImpl  implements StudentService
{
	@Autowired
	private StudentRepository studentRepository;
	
	@Override
	public boolean addStudentDetails(Student std)
	{
		boolean status = false;
		
		try 
		{
			studentRepository.save(std);
			status= true;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			status = false;
		}
		return status;
	}
}
