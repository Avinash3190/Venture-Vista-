package com.example.Venture.Vita.DTO;

import java.time.LocalDateTime;
import java.util.List;

import com.example.Venture.Vita.Entity.CustomTripRequest;

public class CustomTripResponseDTO {

	 private CustomTripRequest request;

		private List<String>  planDetails;   
	    private Integer finalBudget;  
	    private String notes;         
	    private LocalDateTime createdAt = LocalDateTime.now();

	    private String status = "SENT";

		public CustomTripRequest getRequest() {
			return request;
		}

		public void setRequest(CustomTripRequest request) {
			this.request = request;
		}

		public List<String> getPlanDetails() {
			return planDetails;
		}

		public void setPlanDetails(List<String> planDetails) {
			this.planDetails = planDetails;
		}

		public Integer getFinalBudget() {
			return finalBudget;
		}

		public void setFinalBudget(Integer finalBudget) {
			this.finalBudget = finalBudget;
		}

		public String getNotes() {
			return notes;
		}

		public void setNotes(String notes) {
			this.notes = notes;
		}

		public LocalDateTime getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		} 
	    
	    
	    
}
