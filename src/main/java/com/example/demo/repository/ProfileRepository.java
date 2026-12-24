package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Profile;
import com.example.demo.entity.User;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
	
    Optional<Profile> findByEmail(String email);
	
}
