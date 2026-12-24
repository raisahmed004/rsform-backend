package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Qualification;
import com.example.demo.repository.QualificationRepository;

@Service
public class QualificationService {
    @Autowired
    private QualificationRepository qualificationRepository;

    public List<Qualification> getAllQualifications() {
        return qualificationRepository.findAll();
        		
    }
}

