package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.ClientRequest;
import com.example.demo.entity.Lawyer;

public interface LawyerRepository extends JpaRepository<Lawyer, Long> { 
	// ClientRequestRepository.java
	List<ClientRequest> findByLawyerIdAndStatus(Long lawyerId, String status);
	List<ClientRequest> findByLawyerId(Long lawyerId); // optional, for all requests

}
