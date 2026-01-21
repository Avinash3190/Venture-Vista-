package com.example.Venture.Vita.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Venture.Vita.DTO.BillingDTO;
import com.example.Venture.Vita.Services.BillingService;

@RestController
@RequestMapping("/api/Billing")
public class BillingController {

	@Autowired
	private BillingService billingService;
	
	// Create Billing
	@PostMapping("/create")
	@PreAuthorize("hasRole('ADMIN')")
	public BillingDTO  createBilling(@RequestBody BillingDTO dto) {
		return billingService.generatebilling(dto);

	}
	
	// Get All Billing
	@GetMapping("/All")
	@PreAuthorize("hasRole('ADMIN')")
	public List<BillingDTO> getAllBilling(){
		return billingService.getAllBilling();
	}
	
	// Delete Billing By ID 
	
	@DeleteMapping("/Delete/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	 public ResponseEntity<String> deleteBilling(@PathVariable Long id ) {
		billingService.deleteBilling(id);
		
		return ResponseEntity.ok("Billing deleted successfully with id: " + id);
		
	}
	
}
