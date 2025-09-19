package com.example.demo.service;
import org.springframework.stereotype.Service;

import com.example.demo.entity.ClientRequest;
import com.example.demo.entity.Lawyer;
import com.example.demo.entity.Users;
import com.example.demo.repository.ClientRequestRepository;
import com.example.demo.repository.LawyerRepository;

import java.util.List;

@Service
public class LawyerService {

    private final ClientRequestRepository requestRepo;
    private final LawyerRepository lawyerRepo;

    public LawyerService(ClientRequestRepository requestRepo, LawyerRepository lawyerRepo) {
        this.requestRepo = requestRepo;
        this.lawyerRepo = lawyerRepo;
    }

    public List<ClientRequest> getAllRequests() {
        return requestRepo.findAll();
    }

    public Lawyer getLawyerProfile(Long id) {
        return lawyerRepo.findById(id).orElseThrow();
    }
   
    public void acceptRequest(Long requestId) {
        // You can implement logic to mark as accepted
        requestRepo.deleteById(requestId);
    }
 // Fetch pending requests for a lawyer
    public List<ClientRequest> getPendingRequestsForLawyer(Users lawyer) {
        // Use lawyer.getId() instead of the whole object
        return requestRepo.findByLawyerIdAndStatus(lawyer.getId(), "PENDING");
    }

    // Fetch all requests for a lawyer (optional)
    public List<ClientRequest> getAllRequestsForLawyer(Users lawyer) {
        return requestRepo.findByLawyerId(lawyer.getId()); // You might need to create this method
    }
 
    public void declineRequest(Long requestId) {
        // You can implement logic to mark as declined
        requestRepo.deleteById(requestId);
    }

    public void saveRequest(ClientRequest request) {
        requestRepo.save(request);
    }
}
