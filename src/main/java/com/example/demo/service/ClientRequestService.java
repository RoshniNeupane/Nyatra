package com.example.demo.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.ClientRequest;
import com.example.demo.entity.LawyerStatus;
import com.example.demo.entity.Users;
import com.example.demo.repository.ClientRequestRepository;

@Service
public class ClientRequestService {

    @Autowired
    private ClientRequestRepository clientRequestRepository;

    public List<ClientRequest> findByStatus(LawyerStatus status) {
        return clientRequestRepository.findByStatus(status);
    }

    public List<ClientRequest> getPendingRequestsForLawyer(Users lawyer) {
        return clientRequestRepository.findByLawyerAndStatus(lawyer, LawyerStatus.PENDING);
    }

    public List<ClientRequest> getAcceptedRequestsForLawyer(Users lawyer) {
        return clientRequestRepository.findByLawyerAndStatus(lawyer, LawyerStatus.ACCEPTED);
    }

    public List<ClientRequest> getRejectedRequestsForLawyer(Users lawyer) {
        return clientRequestRepository.findByLawyerAndStatus(lawyer, LawyerStatus.REJECTED);
    }

    public ClientRequest findById(Long id) {
        return clientRequestRepository.findById(id).orElse(null);
    }
    public List<ClientRequest> getAllRequestsForLawyer(Users lawyer) {
        return clientRequestRepository.findByLawyer(lawyer);
    }

    public void save(ClientRequest request) {
        clientRequestRepository.save(request);
    }
}
