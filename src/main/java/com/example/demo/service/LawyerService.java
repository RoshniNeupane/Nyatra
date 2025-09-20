//package com.example.demo.service;
//
//import org.springframework.stereotype.Service;
//import com.example.demo.entity.ClientRequest;
//import com.example.demo.entity.Users;
//import com.example.demo.repository.ClientRequestRepository;
//import java.util.List;
//
//@Service
//public class LawyerService {
//
//    private final ClientRequestRepository requestRepo;
//
//    public LawyerService(ClientRequestRepository requestRepo) {
//        this.requestRepo = requestRepo;
//    }
//
//   
//
//    
//    }
//
//
//



package com.example.demo.service;

import com.example.demo.entity.Lawyer;
import com.example.demo.repository.LawyerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LawyerService {

    @Autowired
    private LawyerRepository lawyerRepository;

    public List<Lawyer> getPendingLawyers() {
        return lawyerRepository.findByStatus("PENDING");
    }

    public void acceptLawyer(Long lawyerId) {
        Lawyer lawyer = lawyerRepository.findById(lawyerId).orElse(null);
        if (lawyer != null) {
            lawyer.setStatus("ACCEPTED");
            lawyerRepository.save(lawyer);
        }
    }

    public void rejectLawyer(Long lawyerId) {
        Lawyer lawyer = lawyerRepository.findById(lawyerId).orElse(null);
        if (lawyer != null) {
            lawyer.setStatus("REJECTED");
            lawyerRepository.save(lawyer);
        }
    }

    public List<Lawyer> getAcceptedLawyers() {
        return lawyerRepository.findByStatus("ACCEPTED");
    }

    public List<Lawyer> getRejectedLawyers() {
        return lawyerRepository.findByStatus("REJECTED");
    }

    public void deleteLawyer(Long lawyerId) {
        lawyerRepository.deleteById(lawyerId);
    }

    public Lawyer getLawyerById(Long id) {
        return lawyerRepository.findById(id).orElse(null);
    }

    public void updateLawyer(Lawyer lawyer) {
        lawyerRepository.save(lawyer);
    }
}