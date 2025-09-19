package com.example.Venture.Vita.Entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class CustomTripResponse {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@ManyToOne
    @JoinColumn(name = "request_id", nullable = false)
    private CustomTripRequest request;

	 @ElementCollection
	private List<String>  planDetails;   // Admin's trip plan explanation
    private Integer finalBudget;  // Budget decided by admin
    private String notes;         // Extra notes or instructions
    private LocalDateTime createdAt = LocalDateTime.now();

    private String status = "SENT"; // SENT / PENDING / REJECTED

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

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
