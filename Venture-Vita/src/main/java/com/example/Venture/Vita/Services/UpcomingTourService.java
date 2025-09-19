package com.example.Venture.Vita.Services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Venture.Vita.DTO.TourPackageDTO;
import com.example.Venture.Vita.DTO.UpcomingTourDTO;
import com.example.Venture.Vita.Entity.UpcomingTour;
import com.example.Venture.Vita.Repository.UpcomingTourRepository;

@Service
public class UpcomingTourService {

	
	@Autowired
	private UpcomingTourRepository upcomingTourRepository;
	
	

    // Convert DTO to Entity
    private UpcomingTour toEntity(UpcomingTourDTO dto) {
        UpcomingTour tp = new UpcomingTour();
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
        
        return tp;
    }

    // Convert Entity to DTO
    private UpcomingTourDTO toDTO(UpcomingTour tp) {
        UpcomingTourDTO dto = new UpcomingTourDTO();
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
        return dto;
    }

    // Save or Update
    public UpcomingTourDTO saveOrUpdate(UpcomingTourDTO dto) {
        UpcomingTour saved = upcomingTourRepository.save(toEntity(dto));
        return toDTO(saved);
    }

    // Get All
    public List<UpcomingTourDTO> getAll() {
        return upcomingTourRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Get by ID
    public Optional<UpcomingTourDTO> getById(Long id) {
        return upcomingTourRepository.findById(id)
                .map(this::toDTO);
    }
    
    // Explicit Edit (Update)
    public Optional<UpcomingTourDTO> updateTour(Long id, UpcomingTourDTO dto) {
        return upcomingTourRepository.findById(id).map(existing -> {
            existing.setTitle(dto.getTitle());
            existing.setDestination(dto.getDestination());
            existing.setDescription(dto.getDescription());
            existing.setPrice(dto.getPrice());
            existing.setDuration(dto.getDuration());
            existing.setItinerary(dto.getItinerary());
            existing.setImageUrl(dto.getImageUrl());
            existing.setCategory(dto.getCategory());
            existing.setDifficultyLevel(dto.getDifficultyLevel());
            UpcomingTour updated = upcomingTourRepository.save(existing);
            return toDTO(updated);
        });
    }

    // Delete
    public void deleteById(Long id) {
        upcomingTourRepository.deleteById(id);
    }
	
}
