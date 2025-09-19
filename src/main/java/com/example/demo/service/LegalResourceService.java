package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.LegalResource;
import com.example.demo.repository.LegalResourceRepository;

@Service
public class LegalResourceService {
    @Autowired
    private LegalResourceRepository legalResourceRepository;

    public List<LegalResource> getAllResources() {
        return legalResourceRepository.findAll();
    }
}