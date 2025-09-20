package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Role;
import com.example.demo.entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {
	

	@Query("SELECT u FROM Users u WHERE u.role = com.example.demo.entity.Role.LAWYER " +
	       "AND (LOWER(u.fullName) LIKE LOWER(CONCAT('%', :query, '%')) " +
	       "OR LOWER(u.expertise) LIKE LOWER(CONCAT('%', :query, '%')))")
	List<Users> searchLawyersByNameOrExpertise(@Param("query") String query);
	List<Users> findByRole(Role role);
	long countByRole(Role role);
    List<Users> findAllByRole(Role role);
    Users findByEmail(String email);

	
}
