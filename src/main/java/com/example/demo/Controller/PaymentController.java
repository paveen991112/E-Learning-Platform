package com.example.demo.Controller;




import com.example.demo.Model.Course;
import com.example.demo.Service.CourseService;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller  // ✅ Change from @RestController to @Controller
public class PaymentController {
	
	@Autowired
	private CourseService courseService;
	
	@GetMapping("/payment/{id}")
	public String paymentPage(Model model,@PathVariable("id") Long id) {
		Course course=courseService.getCourseById(id);
		
		  if (course == null) {
		        return "error"; // Handle missing course case
		    }
		  double price = course.getPrice(); // Ensure course has a price field
		    model.addAttribute("course", course);
		    model.addAttribute("price", price);
		    return "payment";// ✅ Now it sends totalAmount to payment.html
	}
	
//	@GetMapping("/payment")
//	public String paymentPage(@RequestParam("price") double price,
//			Model model) {
//	    model.addAttribute("price", price);
//	    return "payment";  // ✅ Now it sends totalAmount to payment.html
//	}
	
	@PostMapping("/create-order")
	@ResponseBody  
	public Map<String, Object> createOrder(@RequestParam("price") int price) {
	    try {
	    	//                                                    Key-Id                       Key-secret
	        RazorpayClient razorpayClient = new RazorpayClient("rzp_test_M5678HjAbCdEf","XyZpQrT12345hijkLMNOP");

	        
	        // Convert totalAmount from rupees to paisa
	        int amountInPaisa = price * 100;

	        JSONObject orderRequest = new JSONObject();
	        orderRequest.put("amount", amountInPaisa);
	        orderRequest.put("currency", "INR");
	        orderRequest.put("receipt", "txn_123456");

	        Order order = razorpayClient.Orders.create(orderRequest);

	        Map<String, Object> response = new HashMap<>();
	        response.put("id", order.get("id"));
	        response.put("amount", order.get("amount"));
	        response.put("currency", order.get("currency"));

	        return response;
	    } catch (RazorpayException e) {
	        throw new RuntimeException("Payment failed: " + e.getMessage());
	    }
	}

    @PostMapping("/payment-success")
    @ResponseBody  // ✅ Ensure this returns text response
    public String paymentSuccess(@RequestParam("razorpay_payment_id") String paymentId) {
        System.out.println("Payment successful with ID: " + paymentId);
        return "order-placed";
    }
    
    
    @GetMapping("/order-success/{id}")
    public String orderSuccessPage( Model model,@PathVariable("id") Long id) {
   	Course course = courseService.getCourseById(id);  
        
       // Add course to model
       model.addAttribute("course", course);
  	
    	
        model.addAttribute("message", "Your course has been accessed successfully!");
        return "order-success";
    }
    

    
}