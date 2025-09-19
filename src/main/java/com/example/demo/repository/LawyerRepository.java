package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Lawyer;

public interface LawyerRepository extends JpaRepository<Lawyer, Long> { }
