package com.example.demo.Validation;



import com.example.demo.Model.Student;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchValid implements ConstraintValidator<PasswordMatch , Student> {

	@Override
	public void initialize(PasswordMatch constraintAnnotation) {
		//Initialization can be empty
		
	}
	
	@Override
	public boolean isValid(Student student, ConstraintValidatorContext context) {
		
		return student.isPasswordMatching();
	}
	
}

