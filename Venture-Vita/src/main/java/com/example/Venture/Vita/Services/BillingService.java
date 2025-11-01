package com.example.Venture.Vita.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Venture.Vita.DTO.BillingDTO;
import com.example.Venture.Vita.Entity.Billing;
import com.example.Venture.Vita.Repository.BillingRepository;
import com.example.Venture.Vita.Services.BillingMailSenderService;

@Service
public class BillingService {
	
	@Autowired
	private BillingRepository billingRepository;
	
	@Autowired
	private BillingMailSenderService billingMailSenderService;
	
	public BillingDTO generatebilling(BillingDTO dto) {
		
		Billing bill = new Billing();
		
		bill.setName(dto.getName());
		bill.setEmail(dto.getEmail());
		bill.setPhone(dto.getPhone());
		bill.setTripName(dto.getTripName());
		bill.setAdults(dto.getAdults());
		bill.setChild(dto.getChild());
		bill.setAmount(dto.getAmount());
		bill.setStatus(dto.getStatus());
		bill.setDate(dto.getDate());
		
		
		 Billing savedBill = billingRepository.save(bill);
		 
		 String subject = "Venture Vita Trip Booking Confirmation -" + savedBill.getTripName();
	        String body = "Dear " + savedBill.getName() + ",\n\n"
	        		+"your trip booking has been successfully confirmed!\n\n"
	        		+"📋 Billing Details:\\n"
	        		+"Trip Name" + savedBill.getTripName() + "\n"
	        		+"Adults" + savedBill.getAdults() + "\n"
	        		+"Children" + savedBill.getChild()+"\n"
	        		+"Date" + savedBill.getDate() + "\n"
	        		+"Total Amount : ₹" + savedBill.getAmount() + "\n"
	        		 + "Status: " + savedBill.getStatus() + "\n\n"
	                 + "Thank you for choosing Venture Vita!\n"
	                 + "We look forward to making your trip amazing.\n\n"
	                 + "Best regards,\n"
	                 + "Venture Vita Team";

	        billingMailSenderService.sendBillingEmail(savedBill.getEmail(), subject, body);
	        		
		 BillingDTO response = new BillingDTO();
		  response.setId(savedBill.getId());
		 response.setName(savedBill.getName());
		 response.setEmail(savedBill.getEmail());
		 response.setPhone(savedBill.getPhone());
		 response.setTripName(savedBill.getTripName());
		 response.setAdults(savedBill.getAdults());
		 response.setChild(savedBill.getChild());
		 response.setAmount(savedBill.getAmount());
		 response.setStatus(savedBill.getStatus());
		 response.setDate(savedBill.getDate());
		 
		 return response;

}
	
	// Get All Billing
	
	public List<BillingDTO> getAllBilling() {
	    List<Billing> billings = billingRepository.findAll();

	    // Convert entity list to DTO list
	    List<BillingDTO> billingDTOs = billings.stream().map(bill -> {
	        BillingDTO dto = new BillingDTO();
	        dto.setId(bill.getId());
	        dto.setName(bill.getName());
	        dto.setEmail(bill.getEmail());
	        dto.setPhone(bill.getPhone());
	        dto.setTripName(bill.getTripName());
	        dto.setAdults(bill.getAdults());
	        dto.setChild(bill.getChild());
	        dto.setAmount(bill.getAmount());
	        dto.setDate(bill.getDate());
	        dto.setStatus(bill.getStatus());
	        return dto;
	    }).toList();

	    return billingDTOs;
	}

}
