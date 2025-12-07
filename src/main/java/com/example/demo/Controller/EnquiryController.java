package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.Model.Enquiry;
import com.example.demo.Service.EnquiryService;

@Controller
@RequestMapping("/enquiry")
public class EnquiryController {

	
	  @Autowired
	    private EnquiryService enquiryService;

	    @PostMapping
	    public String submitEnquiry(@ModelAttribute Enquiry enquiry, Model model) {
	        enquiryService.saveEnquiry(enquiry);
	        model.addAttribute("name", enquiry.getName());
	        model.addAttribute("phone", enquiry.getPhone());
	        
	        return "success"; // Redirect to a success page
	    }
}
