package com.example.Venture.Vita.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Venture.Vita.DTO.BillingDTO;
import com.example.Venture.Vita.Entity.Billing;
import com.example.Venture.Vita.Entity.TourPackage;
import com.example.Venture.Vita.Repository.BillingRepository;
import com.example.Venture.Vita.Repository.TourPackageRepository;
import com.example.Venture.Vita.Services.BillingMailSenderService;

@Service
public class BillingService {
	
	   @Autowired
	    private TourPackageRepository tourPackageRepository;
	
	@Autowired
	private BillingRepository billingRepository;
	
	@Autowired
	private BillingMailSenderService billingMailSenderService;
	
	public BillingDTO generatebilling(BillingDTO dto) {
		
		TourPackage tourPackage = tourPackageRepository.findById(dto.getTourPackageId())
		        .orElseThrow(() -> new RuntimeException("Tour Package not found"));

		
		double basePrice = tourPackage.getPrice();
		double totalAmount = (dto.getAdults() * basePrice) + (dto.getChild() * (basePrice / 2));
		
		Billing bill = new Billing();
		
		bill.setName(dto.getName());
		bill.setEmail(dto.getEmail());
		bill.setPhone(dto.getPhone());
		bill.setTripName(dto.getTripName());
		bill.setAdults(dto.getAdults());
		bill.setChild(dto.getChild());
        bill.setAmount(totalAmount);
		bill.setStatus(dto.getStatus());
		bill.setDate(dto.getDate());
		 bill.setTourpackage(tourPackage);
		
		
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
		 response.setTourPackageId(tourPackage.getId());
		 
		 return response;

}
	
	// Get All Billing
	
	public List<BillingDTO> getAllBilling() {
        return billingRepository.findAll().stream().map(bill -> {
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
            if (bill.getTourpackage() != null) {
                dto.setTourPackageId(bill.getTourpackage().getId());
            }
            return dto;
        }).toList();
    }
	
	// Delete Billing
	
	
	public void deleteBilling(Long id) {
		Billing bill = billingRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Billing not found with id "+ id));
		billingRepository.delete(bill);
	}

	
	
	
}
	
	



