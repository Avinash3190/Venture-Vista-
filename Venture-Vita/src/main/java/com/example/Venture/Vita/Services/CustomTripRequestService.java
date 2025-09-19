package com.example.Venture.Vita.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Venture.Vita.DTO.CustomTripRequestDTO;
import com.example.Venture.Vita.Entity.CustomTripRequest;
import com.example.Venture.Vita.Repository.CustomTripRequestRepository;

@Service
public class CustomTripRequestService {
	
	@Autowired
	private CustomTripRequestRepository customTripRepository;
	
	  // Save new custom trip request
	public CustomTripRequest saveRequest(CustomTripRequestDTO dto) {
        CustomTripRequest request = new CustomTripRequest();
        request.setName(dto.getName());
        request.setDestinations(dto.getDestinations());       
        request.setStartDate(dto.getStartDate());
        request.setEndDate(dto.getEndDate());
     //   request.setPreferredStartDate(dto.getPreferredStartDate());
        request.setDurationDays(dto.getDurationDays());
        request.setNumberOfPeople(dto.getNumberOfPeople());
        request.setSpecialRequests(dto.getSpecialRequests());
        request.setStatus("PENDING"); // default status
        request.setMobileNo(dto.getMobileNo());
        request.setEmail(dto.getEmail());
        request.setTransport(dto.getTransport());
        request.setBudget(dto.getBudget());
        request.setHotelType(dto.getHotelType());
        return customTripRepository.save(request);
    }
	
	// Get All Custom Trip
	
	public List<CustomTripRequest> getAllCustomTripRequests() {
	    return customTripRepository.findAll();
	}
	
	// Get request by ID
    public Optional<CustomTripRequest> getRequestById(Long id) {
        return customTripRepository.findById(id);
    }

    // Approve or Reject request
    public CustomTripRequest updateStatus(Long id, String status) {
        Optional<CustomTripRequest> optional = customTripRepository.findById(id);
        if (optional.isPresent()) {
            CustomTripRequest request = optional.get();
            request.setStatus(status.toUpperCase()); // "APPROVED", "REJECTED", etc.
            return customTripRepository.save(request);
        }
        throw new RuntimeException("Request not found");
    }
	
	

	
}
