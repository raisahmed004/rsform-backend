package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.DeveloperType;
import com.example.demo.repository.DeveloperTypeRepository;

@Service
public class DeveloperTypeService {
    @Autowired
    private DeveloperTypeRepository developerTypeRepository;

    public List<DeveloperType> getAllDeveloperType() {
        return developerTypeRepository.findAll();
        		
    }
}

