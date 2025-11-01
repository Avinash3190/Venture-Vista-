package com.example.Venture.Vita.Services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Venture.Vita.Repository.TourPackageRepository;
import com.example.Venture.Vita.DTO.*;
import com.example.Venture.Vita.Entity.TourPackage;

@Service
public class TourPackageServies {

	@Autowired
	private TourPackageRepository tourPackageRepository;
	
	
	 // Convert DTO to Entity
    private TourPackage toEntity(TourPackageDTO dto) {
        TourPackage tp = new TourPackage();
        tp.setId(dto.getId());
        tp.setTitle(dto.getTitle());
        tp.setDestination(dto.getDestination());
        tp.setDescription(dto.getDescription());
        tp.setPrice(dto.getPrice());
        tp.setDuration(dto.getDuration());
        tp.setItinerary(dto.getItinerary());
        tp.setImageUrl(dto.getImageUrl());
        tp.setCategory(dto.getCategory());
        tp.setDifficultyLevel(dto.getDifficultyLevel());
        tp.setIncludes(dto.getIncludes());
        tp.setHighlights(dto.getHighlights());
        tp.setStartDate(dto.getStartDate());
        tp.setEndDate(dto.getEndDate());
        tp.setOffer(dto.getOffer());
        return tp;
    }

    // Convert Entity to DTO
    private TourPackageDTO toDTO(TourPackage tp) {
        TourPackageDTO dto = new TourPackageDTO();
        dto.setId(tp.getId());
        dto.setTitle(tp.getTitle());
        dto.setDestination(tp.getDestination());
        dto.setDescription(tp.getDescription());
        dto.setPrice(tp.getPrice());
        dto.setDuration(tp.getDuration());
        dto.setItinerary(tp.getItinerary());
        dto.setImageUrl(tp.getImageUrl());
        dto.setCategory(tp.getCategory());
        dto.setDifficultyLevel(tp.getDifficultyLevel());
        dto.setIncludes(tp.getIncludes());
        dto.setHighlights(tp.getHighlights());
        dto.setStartDate(tp.getStartDate());
        dto.setEndDate(tp.getEndDate());
        dto.setOffer(tp.getOffer());
        
        return dto;
    }
    
 // Create or Update
    public TourPackageDTO saveOrUpdate(TourPackageDTO dto) {
        TourPackage saved = tourPackageRepository.save(toEntity(dto));
        return toDTO(saved);
    }

    // Get All Packages
    public List<TourPackageDTO> getAll() {
        return tourPackageRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Get by ID
    public Optional<TourPackageDTO> getById(Long id) {
        return tourPackageRepository.findById(id)
                .map(this::toDTO);
    }

    // Delete
    public void deleteById(Long id) {
        tourPackageRepository.deleteById(id);
    }
	
}
