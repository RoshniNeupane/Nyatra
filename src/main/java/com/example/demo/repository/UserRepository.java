package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.Users;


public interface UserRepository extends JpaRepository<Users, Integer> {
	

	@Query("SELECT u FROM Users u WHERE u.role = com.example.demo.entity.Role.LAWYER " +
	       "AND (LOWER(u.fullName) LIKE LOWER(CONCAT('%', :query, '%')) " +
	       "OR LOWER(u.expertise) LIKE LOWER(CONCAT('%', :query, '%')))")
	List<Users> searchLawyersByNameOrExpertise(@Param("query") String query);

    Users findByEmail(String email);

	
}
