package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Course;
import com.example.demo.Repository.CourseRepository;



@Service
public class CourseService {

	@Autowired
	private CourseRepository courseRepo;
	
	
	//This method is used to retrieve all Course details
	public List<Course> findAllCourse(){
		return courseRepo.findAll();
	}
	
	
	//This method is used to store all the course details in the database
	public Course saveCourse(Course course) {
		return courseRepo.save(course);
	}
	
	//This method is used to delete the course
	public void deleteCourse(Long id) {
		courseRepo.deleteById(id);
	}
	
	
	//This method is used to update its ids
	public Course editById(Long id) {
		
		Optional<Course> optionalCourse=courseRepo.findById(id);
		
		//orElse(null)--- In some cases, if the product Id is not available, it will return null
		return optionalCourse.orElse(null);
	}

	
	// to edit the value
	public Course getCourseById(Long id) {
		// TODO Auto-generated method stub
		return courseRepo.findById(id).orElse(null);
	}


	public void updateCourse(Course course) {
		// TODO Auto-generated method stub
		
		courseRepo.save(course);
	}


	public List<Course> getAllCourses() {
		// TODO Auto-generated method stub
		return courseRepo.findAll();
	}


//	public Course getCourseDetails(Long courseId) {
//        return courseRepo.findById(courseId)
//                .orElseThrow(() -> new RuntimeException("Course not found"));
//    }

	
}
