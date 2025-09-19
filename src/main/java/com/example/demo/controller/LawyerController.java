package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.ClientRequest;
import com.example.demo.entity.Role;
import com.example.demo.entity.Users;
import com.example.demo.service.ClientRequestService;
import com.example.demo.service.UserService;

@Controller
public class LawyerController {

    @Autowired
    private UserService userService;

    @Autowired
    private ClientRequestService clientRequestService;

    @GetMapping("/lawyerDashboard")
    public String indexPage(Model model, @AuthenticationPrincipal Object principal) {
        String username = "Guest";
        String profilePicUrl = "/uploads/blank_profile.jpg";
        Role role = Role.CLIENT;
        Users user = null;

        if (principal instanceof UserDetails userDetails) {
            user = userService.findByEmail(userDetails.getUsername());
        } else if (principal instanceof OAuth2User oauthUser) {
            String email = oauthUser.getAttribute("email");
            user = userService.findByEmail(email);

            
            if (user == null) {
                username = oauthUser.getAttribute("name") != null ? oauthUser.getAttribute("name") : "OAuth User";
                profilePicUrl = oauthUser.getAttribute("picture") != null ? oauthUser.getAttribute("picture") : "/uploads/blank_profile.jpg";
            }
        }

        if (user != null) {
            username = user.getFullName();
            profilePicUrl = user.getProfileImagePath() != null ? user.getProfileImagePath() : profilePicUrl;
            role = user.getRole() != null ? user.getRole() : Role.CLIENT;
        }

        model.addAttribute("username", username);
        model.addAttribute("profilePicUrl", profilePicUrl);
        model.addAttribute("role", role);

        if (role == Role.ADMIN) return "adminDashboard";
        else if (role == Role.LAWYER) return "lawyerDashboard";
        else return "dashboard"; 
    }

    @PostMapping("/requests/accept")
    public String acceptRequest(@RequestParam Long requestId) {
        clientRequestService.updateStatus(requestId, "accepted");
        return "redirect:/lawyerDashboard";
    }

    @PostMapping("/requests/decline")
    public String declineRequest(@RequestParam Long requestId) {
        clientRequestService.updateStatus(requestId, "declined");
        return "redirect:/lawyerDashboard";
    }

}
