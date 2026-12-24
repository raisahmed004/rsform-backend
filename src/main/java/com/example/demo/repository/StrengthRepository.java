package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.demo.entity.Strength;

public interface StrengthRepository extends JpaRepository<Strength, Long> {
	
    
}

