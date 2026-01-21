package com.example.Venture.Vita.Config;

import com.example.Venture.Vita.Security.JwtAuthenticationFilter;
import com.example.Venture.Vita.Services.AdminDetailsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
@Configuration
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtFilter;

    @Autowired
    private AdminDetailsService adminDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/**").permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/tours/all","/api/tours/create","/api/tours/images/{filename:.+}","/api/tours/{id}").permitAll()
                .requestMatchers("/api/tours/{id}","/api/tours/update/{id}","/api/tours/delete/{id}").hasRole("ADMIN")
                .requestMatchers("/api/upcoming-tours/all").permitAll()
                .requestMatchers("/api/upcoming-tours/create","/api/upcoming-tours/{id}","/api/upcoming-tours/update/{id}","/api/upcoming-tours/delete/{id}").hasRole("ADMIN")
                .requestMatchers("/api/custom-trip/create").permitAll()
                .requestMatchers("/api/custom-trip/all", "/api/custom-trip/{id}", "/api/custom-trip/update-status/{id}").hasRole("ADMIN")
                .requestMatchers("/api/email/trip-response").hasRole("ADMIN")
                .requestMatchers("/api/sendMessage/create").permitAll()
                .requestMatchers("/api/sendMessage/all" , "/api/sendMessage/update-status/{id}","/api/sendMessage/delete/{id}").hasRole("ADMIN")
                .requestMatchers("/api/Billing/create" , "/api/Billing/All","/api/Delete/{id}").hasRole("ADMIN")
                .anyRequest().permitAll()
            )
            .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();  // Use this to encode admin passwords
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
            throws Exception {
        return config.getAuthenticationManager();
    }
}