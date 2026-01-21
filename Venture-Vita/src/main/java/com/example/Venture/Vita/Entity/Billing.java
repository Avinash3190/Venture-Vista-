package com.example.Venture.Vita.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Billing {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String Name;
	@Email(message = "Invalid email format")
	@NotBlank(message = "Email is invaild")
	private String Email;
	
	
	@NotBlank(message = "phone is required")
	@Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
	private String Phone;
	
	private String TripName ;
	private Double Amount ;
	
	private String Status = "Paid";// Paid or not
	private int Adults;
	private int Child;
	private String Date;
	
	@ManyToOne
	@JoinColumn(name = "tour_package_id")
	private TourPackage tourpackage ;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public String getPhone() {
		return Phone;
	}
	public void setPhone(String phone) {
		Phone = phone;
	}
	public String getTripName() {
		return TripName;
	}
	public void setTripName(String tripName) {
		TripName = tripName;
	}
	

	public Double getAmount() {
		return Amount;
	}
	public void setAmount(Double amount) {
		Amount = amount;
	}
	public String getDate() {
		return Date;
	}
	public void setDate(String date) {
		Date = date;
	}
	public String getStatus() {
		return Status;
	}
	public void setStatus(String status) {
		Status = status;
	}
	
	public int getAdults() {
		return Adults;
	}
	public void setAdults(int adults) {
		Adults = adults;
	}
	public int getChild() {
		return Child;
	}
	public void setChild(int child) {
		Child = child;
	}
	public TourPackage getTourpackage() {
		return tourpackage;
	}
	public void setTourpackage(TourPackage tourpackage) {
		this.tourpackage = tourpackage;
	}
	
	
	
	
}
