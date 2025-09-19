//package com.example.demo.repository;
//
//
//
//import java.util.List;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//@Repository
//public interface LawyerRepository extends JpaRepository<Lawyer, Long> {
//
//    List<Lawyer> findByExpertiseContainingIgnoreCase(String expertise);
//
//    List<Lawyer> findByExpertiseContainingIgnoreCaseAndExperienceGreaterThanEqual(String expertise, int experience);
//}
