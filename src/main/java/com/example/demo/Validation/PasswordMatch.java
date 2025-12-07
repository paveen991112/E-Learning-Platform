package com.example.demo.Validation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


import java.lang.annotation.ElementType;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

//Custom annotation for password matching
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PasswordMatchValid.class)
public @interface PasswordMatch {
 String message() default "Passwords do not match";
 Class<?>[] groups() default {};
 Class<? extends Payload>[] payload() default {};
 
}