package com.example.Venture.Vita.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Venture.Vita.DTO.UpcomingTourDTO;
import com.example.Venture.Vita.Services.UpcomingTourService;

@RestController
@RequestMapping("/api/upcoming-tours")
public class UpcomingTourController {
	
	
	@Autowired
    private UpcomingTourService upcomingTourService;

    //  Create a new upcoming tour
    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UpcomingTourDTO> create(@RequestBody UpcomingTourDTO dto) {
        return ResponseEntity.ok(upcomingTourService.saveOrUpdate(dto));
    }

    //  Get all upcoming tours
    @GetMapping("/all")
    //@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UpcomingTourDTO>> getAll() {
        return ResponseEntity.ok(upcomingTourService.getAll());
    }

    // Get single upcoming tour by ID
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UpcomingTourDTO> getById(@PathVariable Long id) {
        return upcomingTourService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //  Update existing upcoming tour
    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UpcomingTourDTO> update(@PathVariable Long id, @RequestBody UpcomingTourDTO dto) {
        return upcomingTourService.updateTour(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //  Delete upcoming tour
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        upcomingTourService.deleteById(id);
        return ResponseEntity.ok("Upcoming tour deleted successfully");
    }

}
