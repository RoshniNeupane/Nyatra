package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.ClientRequest;
import com.example.demo.entity.Users;

public interface ClientRequestRepository extends JpaRepository<ClientRequest, Long> { 
	List<ClientRequest> findByLawyerAndStatus(Users lawyer, String status);


	List<ClientRequest> findByLawyer(Users lawyer); 
	
}
