package com.example.Venture.Vita.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Venture.Vita.Entity.CustomTripRequest;
import com.example.Venture.Vita.Entity.CustomTripResponse;
import com.example.Venture.Vita.Repository.CustomTripResponseRepository;

@Service
public class CustomTripResponseService {

	 @Autowired
	    private CustomTripResponseRepository responseRepository;

	    @Autowired
	    private EmailService emailService;
	    
	    
	    public CustomTripResponse createResponse(CustomTripRequest request, CustomTripResponse response) throws Exception {
	        response.setRequest(request);

	        // Save in DB
	        CustomTripResponse savedResponse = responseRepository.save(response);

	        // Send email with PDF
	        emailService.sendResponseEmail(request, savedResponse);

	        return savedResponse;
	    }
	
}
