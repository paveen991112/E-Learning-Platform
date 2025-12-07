package com.example.demo.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;

import com.example.demo.Model.Student;
import com.example.demo.Repository.StudentRepository;


@Service
public class StudentService {

	
	@Autowired
	private StudentRepository studentRepo;
	
	// to list the student details into the database using arrayList
	public List<String> registerUser(Student student, BindingResult bindingResult){
		
		List<String> errors=new ArrayList<>();
		
		// here, we can check the username already existe or not , if exits the errors will be throw that is username already exits
		if(studentRepo.findByUsername(student.getUsername())!=null) {
			
			errors.add("Username already exits");
		}
		
		//default error occurs in student registration  
		if(bindingResult.hasErrors()) {
			
			for(ObjectError error:bindingResult.getAllErrors()) {
				
				errors.add(error.getDefaultMessage());
			}
		}
		
		// check the password and confirmPassword matching or not
		if(!student.isPasswordMatching()) {
			
			errors.add("password and conform password must be same");
		}
		
		if(errors.isEmpty()) {
			studentRepo.save(student);
		}
		
		return errors;
	}
	
	//Login process 
	public Student loginUser(String username,String password ) {
		
		Student student=studentRepo.findByUsername(username);
		
		
		if(student!=null && student.getPassword().equals(password)) {
			
			return student;
		}
		
		return null;
	}

	
	
	
	
	
	
	
}
