package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Model.Course;
import com.example.demo.Service.CourseService;


@Controller
public class AdminController {
		
	// final---it cannot change the value that is final
	//variables used to store admin user_name and password
	private static final String ADMIN_USER="Pavith";
	private static final String ADMIN_PASSWORD="Pavith#2002";
	
	@Autowired
	private CourseService courseServ;
	
	//This method used to show admin login form
	@GetMapping("/Admin/loginPage")
	public String showAdminLoginForm() {
		
		//Admin--Name of the folder in templates
		//login-- name og th 
		return "Admin/adminLoginPage";
	}
	
	// Handles the post login request to authenticate the main credentials
	// username"Admin",password="Admin@123"
	
	@PostMapping("/Admin/loginPage")
	public String login(@RequestParam("username") String username,
						@RequestParam("password") String password, Model model) {
		
		
		//Validating Credentials
		if(ADMIN_USER.equals(username) && ADMIN_PASSWORD.equals(password)) {
			// return "redirect:/Admin/courses";
			return "redirect:/admin/course";
		}
		else {
			model.addAttribute("Error","Invalid username and password");
			return "Admin/adminLoginPage";
		}
	}
	
	@GetMapping("/admin/addcourse")
	public String showAddProduct(Model model) {
		model.addAttribute("course",new Course());
		
		//It returns addProduct.html file
		return "Admin/addCourses";
	}
	
	@PostMapping("/admin/addcourse")
	public String addProduct(@ModelAttribute Course course) {
		
		courseServ.saveCourse(course);
		return "redirect:/admin/course";
	}
	
	//To view all products from the admin side.
	@GetMapping("/admin/course")
	public String showAdminProducts(Model model) {
		
		List<Course> courses=courseServ.findAllCourse();
		model.addAttribute("courses", courses);
		return "Admin/adminCourse";
	}
	
	//To deleting the product from admin side
	@GetMapping("/admin/course/delete")
	public String deleteProduct(@RequestParam("id") Long id) {
		
		courseServ.deleteCourse(id);
		return "redirect:/admin/course";
	}
	
	
	@GetMapping("/admin/course/edit/{id}")
	public String showUpdateProduct(@PathVariable Long id,Model model) {
		
		Course course=courseServ.getCourseById(id);
		
		
		 if (course == null) {
	            return "redirect:/admin/courses?error=CourseNotFound";
	        }
		model.addAttribute("course", course);
		return "Admin/editCourse";
	}
	
	@PostMapping("/admin/course/edit/{id}")
	public String updateCourse(@PathVariable Long id,@ModelAttribute("course") Course course) {
		
		Course existingCourse=courseServ.getCourseById(id);
		
		if(existingCourse!=null) {
			
			existingCourse.setTitle(course.getTitle());
			existingCourse.setDescription(course.getDescription());
			existingCourse.setPrice(course.getPrice());
			existingCourse.setLesson(course.getLesson());
			existingCourse.setImageUrl(course.getImageUrl());
			
			
			courseServ.updateCourse(existingCourse);
			
		}
		
		return "redirect:/admin/course";
	}
	

	
}
