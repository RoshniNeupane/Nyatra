
package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.ClientRequest;
import com.example.demo.entity.Lawyer;

public interface LawyerRepository extends JpaRepository<Lawyer, Long> { 
//	
//	List<ClientRequest> findByLawyerIdAndStatus(Long id, String status);
	  Optional<Lawyer> findById(Long id); 
	  List<Lawyer> findByStatus(String status);

}
