package com.example.Venture.Vita.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Venture.Vita.DTO.AdminDTO;
import com.example.Venture.Vita.Services.AdminService;

@RestController
@RequestMapping("/api/auth")
public class AdminController {

	
    @Autowired
    private AdminService adminService;

    //  Admin Registration
    @PostMapping("/register")
   // @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AdminDTO> register(@RequestBody AdminDTO adminDTO) {
        AdminDTO registeredAdmin = adminService.registerAdmin(adminDTO);
        return ResponseEntity.ok(registeredAdmin);
    }

    //  Admin Login – return JWT token
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AdminDTO adminDTO) {
        String jwt = adminService.login(adminDTO.getUsername(), adminDTO.getPassword());
        return ResponseEntity.ok().body("Bearer " + jwt);
    }
}
