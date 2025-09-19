package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.ClientRequest;
import com.example.demo.entity.Users;
import com.example.demo.repository.ClientRequestRepository;

@Service
public class ClientRequestService {

    private final ClientRequestRepository clientRequestRepository;

    public ClientRequestService(ClientRequestRepository clientRequestRepository) {
        this.clientRequestRepository = clientRequestRepository;
    }

    public List<ClientRequest> getPendingRequestsForLawyer(Users lawyer) {
        return clientRequestRepository.findByLawyerAndStatus(lawyer, "PENDING");
    }

    public void updateStatus(Long requestId, String status) {
        Optional<ClientRequest> requestOptional = clientRequestRepository.findById(requestId);
        if (requestOptional.isPresent()) {
            ClientRequest request = requestOptional.get();
            request.setStatus(status);
            clientRequestRepository.save(request);
        }
    }
}
