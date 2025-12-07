package com.example.demo.Model;

import java.util.*;

public class Cart {

	
	// In cart , user will add multiple products, hence products class is loaded as list
	public List<Course> courses=new ArrayList<>();
	
	
	//To add products into card
	public void addCourse(Course course) {
		
		courses.add(course);
		
	}
	
	//to list all the products in the cart
	public List<Course> getCourse(){
		return courses;
	}
	
	public void CartClear() {
		courses.clear();
		
	}
	
	//To Claculate total amount on the cart
	public double getTotalAmount() {
		return courses.stream().mapToDouble(Course::getPrice).sum();
		
	}
	
	
	public void removeCourse(Long courseId) {
		// TODO Auto-generated method stub
		courses.removeIf(course -> course.getId().equals(courseId));
		
	}
	
	
	
	
}
