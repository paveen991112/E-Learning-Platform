package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Enquiry;
import com.example.demo.Repository.EnquiryRepository;

@Service
public class EnquiryService {

	
	 @Autowired
	    private EnquiryRepository enquiryRepo;

	    public void saveEnquiry(Enquiry enquiry) {
	        enquiryRepo.save(enquiry);
	    }
}
