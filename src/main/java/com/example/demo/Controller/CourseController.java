package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



import com.example.demo.Model.Course;

import com.example.demo.Service.CourseService;




@Controller
public class CourseController {
	
	
	@Autowired
	private CourseService courseServ;
	
	
	
	@GetMapping("/home")
	public String HomePage( ) {
		return "HomePage";
	}
	
	
	
	@GetMapping("/courses")
	public String showCourse(Model model) {
		
		List<Course> courses=courseServ.findAllCourse();
		model.addAttribute("courses",courses);
		return "Course";
		
	}
	
	@GetMapping("/viewCourse/{id}")
	public String viewCourse(Model model,@PathVariable Long id) {
		
		Course course=courseServ.getCourseById(id);
		model.addAttribute("course",course);
		return "viewDetails";
	}
	
	
	
	@GetMapping("/studyCourse/{id}")
	
	public String studyCourse(Model model, @PathVariable Long id) {
		Course course=courseServ.getCourseById(id);
		model.addAttribute("course",course);
		return "study";
	}
	
//	//Method to add the products into the cart
//		@PostMapping("/cart")
//		public String addToCard(Long courseId, HttpSession session) {
//			
//			Cart cart=(Cart) session.getAttribute("cart");
//			
//			if(cart==null) {
//				
//				cart=new Cart();
//				session.setAttribute("cart", cart);
//			}
//			
//			Course course=courseServ.editById(courseId);
//			
//			if(course!=null) {
//				
//				cart.addCourse(course);
//			}
//			
//			return "redirect:/courses";
//			
//		}
//		
//		
//		
//		@GetMapping("/cart")
//		public String viewCart(HttpSession session, Model model) {
//			
//			Cart cart=(Cart) session.getAttribute("cart");
//			
//			if(cart==null) {
//				
//				cart=new Cart();
//				
//			}
//			
//			
//			model.addAttribute("cartCourses", cart.getCourse());
//			model.addAttribute("totalAmount",cart.getTotalAmount());
//			
//			
//			return "cartPage";
//			
//		}
//		
//		@PostMapping("/cart/remove")
//		public String removeFromCart( Long courseId, HttpSession session) {
//		    Cart cart = (Cart) session.getAttribute("cart");
//		    
//		    if (cart != null) {
//		    	cart.removeCourse(courseId);
//		    }
//		    
//		    return "redirect:/cart";  // Redirect back to cart after removing
//		}
//		

}
