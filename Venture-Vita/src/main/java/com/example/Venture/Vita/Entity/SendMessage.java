package com.example.Venture.Vita.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class SendMessage {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	private String name;
	
	 @Email(message = "Invalid email format")
	 @NotBlank(message = "Email is required")
	private String email;
	
	 @NotBlank(message = "phone is required")
	 @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
	private String phone;
	 
	 @NotBlank(message = "subject is required")
	private String subject ; // feedback ,custom trip Planning , general inquery 
	 
	 @NotBlank(message = "Message is required")
	 private String message;
	 
	private String status = "Pending"; // Contact / PENDING / REJECTED
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
}
