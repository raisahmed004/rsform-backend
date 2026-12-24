package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Qualification;
import com.example.demo.entity.Technologies;
import com.example.demo.repository.QualificationRepository;
import com.example.demo.repository.TechnologiesRepository;

@Service
public class TechnologiesService {
    @Autowired
    private TechnologiesRepository technologiesRepository;

    public List<Technologies> getAllTechnologies() {
        return technologiesRepository.findAll();
        		
    }

	
}

