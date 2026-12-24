package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Profile;
import com.example.demo.entity.User;
import com.example.demo.repository.ProfileRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.util.JwtUtil;

@RestController
@CrossOrigin(origins = {"http://localhost:4200", "http://myprofile.local:8080"})
@RequestMapping("/profile")
public class ProfileController {
 
    @Autowired
    private ProfileRepository profileRepository;

    @PostMapping("/registration")
    
    public ResponseEntity<?> registerUser(@RequestBody Profile profile) {
        if (profileRepository.findByEmail(profile.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email is already taken");
        }
     
        profileRepository.save(profile);
        return ResponseEntity.ok("profile registered successfully");
    }
}
