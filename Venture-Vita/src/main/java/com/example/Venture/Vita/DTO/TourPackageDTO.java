package com.example.Venture.Vita.DTO;

import java.util.List;

import jakarta.persistence.Column;

public class TourPackageDTO {

	
	 private Long id;
	    private String title;
	    private String destination;
	    private String description;
	    private Double price;
	    private String duration;
	    private List<String> itinerary;
	    private String imageUrl;
	    private String Category ;// Advanture , Culture , Nature , Historical etc 
	    private String DifficultyLevel ; // Challenging , Moderate , Extreme
	    private List<String> includes; 
	    private List<String> highlights;
	    private String startDate;
	    private String endDate;
	    private String offer ; 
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
		
		public List<String> getItinerary() {
			return itinerary;
		}
		public void setItinerary(List<String> itinerary) {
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
		public List<String> getIncludes() {
			return includes;
		}
		public void setIncludes(List<String> includes) {
			this.includes = includes;
		}
		public List<String> getHighlights() {
			return highlights;
		}
		public void setHighlights(List<String> highlights) {
			this.highlights = highlights;
		}
		public String getStartDate() {
			return startDate;
		}
		public void setStartDate(String startDate) {
			this.startDate = startDate;
		}
		public String getEndDate() {
			return endDate;
		}
		public void setEndDate(String endDate) {
			this.endDate = endDate;
		}
		public String getOffer() {
			return offer;
		}
		public void setOffer(String offer) {
			this.offer = offer;
		}
		
		
	    
		
		
	    
	    
}
