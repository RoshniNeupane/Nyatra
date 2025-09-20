package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.AcceptedClient;
import com.example.demo.entity.Users;

@Repository
public interface AcceptedClientRepository extends JpaRepository<AcceptedClient, Long> {
    List<AcceptedClient> findByLawyer(Users lawyer);
    Optional<AcceptedClient> findByRequestId(Long requestId);
   

}
