package com.example.Venture.Vita.Controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.Venture.Vita.DTO.TourPackageDTO;
import com.example.Venture.Vita.Services.TourPackageServies;

@RestController
@RequestMapping("/api/tours")
public class TourPackageController {

	 @Autowired
	    private TourPackageServies tourPackageServies;
	 
/*	@PostMapping("/create")
	//@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TourPackageDTO> createTour(@RequestBody TourPackageDTO dto) {
        TourPackageDTO created = tourPackageServies.saveOrUpdate(dto);
        return ResponseEntity.ok(created);
    } */
	 
	 @PostMapping("/create")
	 public ResponseEntity<TourPackageDTO> createTour(
	         @RequestPart("tour") TourPackageDTO dto,
	         @RequestPart(value = "image", required = false) MultipartFile file) {
	     try {
	         if (file != null && !file.isEmpty()) {
	             // save file
	             String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
	             Path filePath = Paths.get("uploads/", fileName);
	             Files.createDirectories(filePath.getParent());
	             Files.write(filePath, file.getBytes());

	             // set URL in DTO
	           //  dto.setImageUrl("/api/images/" + fileName);
	             dto.setImageUrl( fileName);
	         }

	         TourPackageDTO created = tourPackageServies.saveOrUpdate(dto);
	         return ResponseEntity.ok(created);

	     } catch (Exception e) {
	         return ResponseEntity.internalServerError().build();
	     }
	 }


    // Get all tours
    @GetMapping("/all")
   // @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<TourPackageDTO>> getAllTours() {
        return ResponseEntity.ok(tourPackageServies.getAll());
    }
    
    // get Image 
    @GetMapping("/images/{filename:.+}")
    public ResponseEntity<byte[]> getImage(@PathVariable String filename) {
        try {
            Path imagePath = Paths.get("uploads/").resolve(filename).normalize();
            byte[] imageBytes = Files.readAllBytes(imagePath);

            // detect content type (jpg, png, webp, etc.)
            String contentType = Files.probeContentType(imagePath);

            return ResponseEntity.ok()
                    .header("Content-Type", contentType != null ? contentType : "application/octet-stream")
                    .body(imageBytes);

        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    //  Get tour by ID
    @GetMapping("/{id}")

    public ResponseEntity<TourPackageDTO> getById(@PathVariable Long id) {
        return tourPackageServies.getById(id)
                .map(dto -> {
                    // build full image URL before returning
                    if (dto.getImageUrl() != null) {
                        dto.setImageUrl("http://localhost:8080/api/tours/images/" + dto.getImageUrl());
                    }
                    return ResponseEntity.ok(dto);
                })
                .orElse(ResponseEntity.notFound().build());
    }

   /* @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TourPackageDTO> getById(@PathVariable Long id) {
        return tourPackageServies.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }*/

    //  Update existing tour (Admin can update image, description, etc.)
    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TourPackageDTO> updateTour(@PathVariable Long id, @RequestBody TourPackageDTO dto) {
        dto.setId(id); // ensure ID is set for update
        TourPackageDTO updated = tourPackageServies.saveOrUpdate(dto);
        return ResponseEntity.ok(updated);
    }

    //  Delete tour by ID
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteTour(@PathVariable Long id) {
        tourPackageServies.deleteById(id);
        return ResponseEntity.ok("Tour deleted successfully");
    }
}
