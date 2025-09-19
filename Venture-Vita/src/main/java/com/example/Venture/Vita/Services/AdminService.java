package com.example.Venture.Vita.Services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.Venture.Vita.DTO.AdminDTO;
import com.example.Venture.Vita.Entity.Admin;
import com.example.Venture.Vita.Repository.AdminRepository;
import com.example.Venture.Vita.Security.JwtUtil;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private AdminDetailsService adminDetailsService;

    @Autowired
    private JwtUtil jwtUtil;

    //  Register new Admin
    public AdminDTO registerAdmin(AdminDTO dto) {
        Admin admin = new Admin();
        admin.setName(dto.getName());
        admin.setUsername(dto.getUsername());
        admin.setPassword(passwordEncoder.encode(dto.getPassword())); // secure

        Admin saved = adminRepo.save(admin);

        AdminDTO response = new AdminDTO();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setUsername(saved.getUsername());
        return response;
    }

    //  Admin Login – return JWT
    public String login(String username, String password) {
        // Authenticate credentials
        Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        // If authentication succeeds, generate JWT
        if (authentication.isAuthenticated()) {
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            return jwtUtil.generateToken(userDetails);
        } else {
            throw new RuntimeException("Invalid username or password");
        }
    }

}
