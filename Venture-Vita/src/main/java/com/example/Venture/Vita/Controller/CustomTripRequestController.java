package com.example.Venture.Vita.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Venture.Vita.DTO.CustomTripRequestDTO;
import com.example.Venture.Vita.Entity.CustomTripRequest;
import com.example.Venture.Vita.Services.CustomTripRequestService;

@RestController
@RequestMapping("/api/custom-trip")
//@CrossOrigin(origins = "*")
public class CustomTripRequestController {

	
	 @Autowired
	    private CustomTripRequestService customTripRequestService;
	 
	// Create new custom trip request
	    @PostMapping("/create")
	    public ResponseEntity<CustomTripRequest> createCustomTrip(@RequestBody CustomTripRequestDTO dto) {
	        CustomTripRequest savedRequest = customTripRequestService.saveRequest(dto);
	        return ResponseEntity.ok(savedRequest);
	    }

	    // Get all custom trip requests
	    @GetMapping("/all")
	    @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<List<CustomTripRequest>> getAllCustomTrips() {
	        return ResponseEntity.ok(customTripRequestService.getAllCustomTripRequests());
	    }

	    // Get custom trip request by ID
	    @GetMapping("/{id}")
	    @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<CustomTripRequest> getRequestById(@PathVariable Long id) {
	        Optional<CustomTripRequest> request = customTripRequestService.getRequestById(id);
	        return request.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	    }

	    // Approve or Reject a trip request
	    @PutMapping("/update-status/{id}")
	    @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<CustomTripRequest> updateStatus(@PathVariable Long id, @RequestParam String status) {
	        try {
	            CustomTripRequest updated = customTripRequestService.updateStatus(id, status);
	            return ResponseEntity.ok(updated);
	        } catch (RuntimeException e) {
	            return ResponseEntity.notFound().build();
	        }
	    }
}
