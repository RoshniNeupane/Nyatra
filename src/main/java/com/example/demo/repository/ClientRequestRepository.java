

package com.example.demo.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.ClientRequest;
import com.example.demo.entity.LawyerStatus;
import com.example.demo.entity.Users;
@Repository
public interface ClientRequestRepository extends CrudRepository<ClientRequest, Long> {
    List<ClientRequest> findByStatus(LawyerStatus status);
    List<ClientRequest> findByLawyerAndStatus(Users lawyer, LawyerStatus status);
    List<ClientRequest> findByLawyer(Users lawyer); 
}
