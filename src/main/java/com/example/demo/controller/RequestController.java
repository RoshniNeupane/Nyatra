package com.example.demo.controller;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.cloudinary.CloudinaryService;
import com.example.demo.entity.AcceptedClient;
import com.example.demo.entity.ClientRequest;
import com.example.demo.entity.LawyerStatus;
import com.example.demo.entity.Users;
import com.example.demo.repository.AcceptedClientRepository;
import com.example.demo.service.ClientRequestService;
import com.example.demo.service.UserService;

@Controller
public class RequestController {

    @Autowired
    private ClientRequestService clientRequestService;

    @Autowired
    private UserService userService;
       
    @Autowired
    private AcceptedClientRepository clientRepo;
    @Autowired
    private CloudinaryService cloudinaryService;

    @GetMapping("/clientDashboard")
    public String clientDashboard(Model model) {
        List<ClientRequest> pendingRequests = clientRequestService.findByStatus(LawyerStatus.PENDING);
        List<ClientRequest> acceptedRequests = clientRequestService.findByStatus(LawyerStatus.ACCEPTED);
        List<ClientRequest> rejectedRequests = clientRequestService.findByStatus(LawyerStatus.REJECTED);

        model.addAttribute("pendingRequests", pendingRequests);
        model.addAttribute("acceptedRequests", acceptedRequests);
        model.addAttribute("rejectedRequests", rejectedRequests);

        return "dashboard";
    }
    @PostMapping("/submitRequest")
    public String submitRequest(
            @RequestParam("lawyerId") Long lawyerId,
            @RequestParam("userName") String clientName,
            @RequestParam("topic") String requestTitle,
            @RequestParam("request") String requestDescription,
            @RequestParam("nid") MultipartFile nidFile,
            @RequestParam("casefile") MultipartFile caseFile) {

        try {
            Map nidUpload = cloudinaryService.uploadFile(nidFile);
            Map caseUpload = cloudinaryService.uploadFile(caseFile);

            String nidUrl = nidUpload.get("secure_url").toString();
            String caseUrl = caseUpload.get("secure_url").toString();

            ClientRequest request = new ClientRequest();
            request.setClientName(clientName);
            request.setRequestTitle(requestTitle);
            request.setRequestDescription(requestDescription);
            request.setSubmittedTime(LocalDateTime.now());
            request.setStatus(LawyerStatus.PENDING);
            request.setNidFilePath(nidUrl);
            request.setCaseFilePath(caseUrl);

            Users lawyer = userService.findById(lawyerId);
            request.setLawyer(lawyer);

            clientRequestService.save(request);

        } catch (IOException e) {
            e.printStackTrace();
        }

        return "redirect:/dashboard";
    }
    @PostMapping("/request/{id}/accept")
    public String acceptRequest(@PathVariable("id") Long id, @AuthenticationPrincipal Object principal) {
        // 1️⃣ Fetch client request
        ClientRequest request = clientRequestService.findById(id);
        if (request != null) {
        
            request.setStatus(LawyerStatus.ACCEPTED);
            clientRequestService.save(request);

            Users lawyer = null;
            if (principal instanceof UserDetails userDetails) {
                lawyer = userService.findByEmail(userDetails.getUsername());
            } else if (principal instanceof OAuth2User oauthUser) {
                String email = oauthUser.getAttribute("email");
                lawyer = userService.findByEmail(email);
            }

            if (lawyer != null) {
            
                AcceptedClient client = new AcceptedClient();
                client.setRequestId(request.getId()); 
                client.setName(request.getClientName());
                client.setCaseType(request.getCaseType());
                client.setLastMessage("Case accepted. Looking forward to working with you!");
                client.setTimestamp("Just now");
                client.setUnread(1);
                client.setOnline(false);
                client.setLawyer(lawyer);
                clientRepo.save(client);
            }
        }
        return "redirect:/lawyerDashboard";
    }

    @PostMapping("/request/{id}/reject")
    public String rejectRequest(@PathVariable("id") Long id) {
        ClientRequest request = clientRequestService.findById(id);
        if (request != null) {
            request.setStatus(LawyerStatus.REJECTED);
            clientRequestService.save(request);

            // Remove from AcceptedClient if exists
            Optional<AcceptedClient> optionalClient = clientRepo.findByRequestId(id);
            optionalClient.ifPresent(clientRepo::delete);
        }
        return "redirect:/lawyerDashboard";
    }

}
