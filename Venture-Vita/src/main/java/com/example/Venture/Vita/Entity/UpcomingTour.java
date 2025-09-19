package com.example.Venture.Vita.Entity;

import jakarta.persistence.*;

@Entity
public class UpcomingTour {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String title;
	    private String destination;
	    private String description;
	    private Double price;
	    private String duration;
	    private String itinerary;
	    private String imageUrl;
	    private String Category ;// Advanture , Culture , Nature , Historical etc 
	    private String DifficultyLevel ;  // Challenging , Moderate , Extreme
	    
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public String getDestination() {
			return destination;
		}
		public void setDestination(String destination) {
			this.destination = destination;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public Double getPrice() {
			return price;
		}
		public void setPrice(Double price) {
			this.price = price;
		}
		public String getDuration() {
			return duration;
		}
		public void setDuration(String duration) {
			this.duration = duration;
		}
		public String getItinerary() {
			return itinerary;
		}
		public void setItinerary(String itinerary) {
			this.itinerary = itinerary;
		}
		public String getImageUrl() {
			return imageUrl;
		}
		public void setImageUrl(String imageUrl) {
			this.imageUrl = imageUrl;
		}
		public String getCategory() {
			return Category;
		}
		public void setCategory(String category) {
			Category = category;
		}
		public String getDifficultyLevel() {
			return DifficultyLevel;
		}
		public void setDifficultyLevel(String difficultyLevel) {
			DifficultyLevel = difficultyLevel;
		}
	    
	    
	
}
