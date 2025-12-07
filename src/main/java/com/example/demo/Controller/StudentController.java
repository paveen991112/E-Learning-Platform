package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.Model.Course;

import com.example.demo.Model.Student;

import com.example.demo.Service.CourseService;
import com.example.demo.Service.StudentService;

import jakarta.validation.Valid;




@Controller
public class StudentController {

	@Autowired
	private StudentService studentServ;
	
	@Autowired
	private CourseService courseServ;
	
	@GetMapping("/")
	public String frontPage() {
		return "frontPage";
	}
	
	@GetMapping("/loginPage")
	public String login(){
		
		return "loginPage";
	}
	
//	@PostMapping("/loginPage")
//	public String registerUser(@Valid Student student, BindingResult result, Model model) {
//		
//		List<String> error=studentServ.registerUser(student, result);
//		
//		if(!error.isEmpty()) {
//			
//			model.addAttribute("errors",error);
//			return "loginPage";
//		}
//		
//		// It helps to load the "login.html" file by using the path or url
//		
//		return "redirect:/login";
//	}
//	
//	@PostMapping("/login")
//	public String registerStudent(String username, String password, Model model) {
//		
//		Student student=studentServ.loginUser(username, password);
//		if(student!=null) {
//			
//			List<Course> courses=courseServ.findAllCourse();
//			model.addAttribute("courses", courses);
//			return "Course";
//			
//			
//		}
//		return "loginPage";
//	}
	
	
	
	

    @PostMapping("/register")
    public String registerUser(
    		@Valid Student student, BindingResult result, Model model) {
    	
    	List<String> error=studentServ.registerUser(student, result);
//
//        if (!password.equals(confirmPassword)) {
//            model.addAttribute("errors", "Passwords do not match!");
//            return "register";
//        }
    	
			if(!error.isEmpty()) {
						
						model.addAttribute("errors",error);
						return "loginPage";
					}

        System.out.println("Registration succesfull");
//        model.addAttribute("message", "Registration successful!");
        return "/loginPage";
    }

    @PostMapping("/loginPage")
    public String loginUser(String username, String password, Model model) {
    	
    	Student student=studentServ.loginUser(username, password); 

			if(student!=null) {
						
						List<Course> courses=courseServ.findAllCourse();
						model.addAttribute("courses",courses);
						
						return "HomePage";
					}
					
					
					model.addAttribute("error","Inavlid username or password");
					return "loginPage";
					
				}
    
   
    
    
    
    
    
}
