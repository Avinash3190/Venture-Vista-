package com.example.Venture.Vita.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Venture.Vita.Entity.CustomTripRequest;
import com.example.Venture.Vita.Entity.CustomTripResponse;
import com.example.Venture.Vita.Repository.CustomTripRequestRepository;
import com.example.Venture.Vita.Repository.CustomTripResponseRepository;
import com.example.Venture.Vita.Services.CustomTripResponseService;
import com.example.Venture.Vita.Services.EmailService;

@RestController
@RequestMapping("/api/email/trip-response")
public class EmailResponseController {

	 @Autowired
	    private CustomTripRequestRepository requestRepo;

	 @Autowired
	    private CustomTripResponseService responseService;

	    @Autowired
	    private EmailService emailService;

	    @PostMapping("/{requestId}")
	    public ResponseEntity<?> sendResponse(
	            @PathVariable Long requestId,
	            @RequestBody CustomTripResponse response) {
	        try {
	            CustomTripRequest request = requestRepo.findById(requestId)
	                    .orElseThrow(() -> new RuntimeException("Request not found"));

	            CustomTripResponse savedResponse = responseService.createResponse(request, response);

	            return ResponseEntity.ok(savedResponse);
	        } catch (Exception e) {
	            return ResponseEntity.badRequest().body("Error sending response: " + e.getMessage());
	        }
	    }
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	   

	    
	    
	    
	    
	    
}
