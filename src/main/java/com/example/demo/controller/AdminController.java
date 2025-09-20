package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.entity.Role;
import com.example.demo.entity.Users;
import com.example.demo.service.UserService;

@Controller
public class AdminController {

    @Autowired
    private UserService userService;

    @GetMapping("/adminDashboard")
    public String adminDashboard(Model model, @AuthenticationPrincipal Object principal) {
        Users admin = null;
        String username = "Admin";
        String profilePicUrl = "/uploads/blank_profile.jpg";

        if (principal instanceof UserDetails userDetails) {
            admin = userService.findByEmail(userDetails.getUsername());
        }

        if (admin != null) {
            username = admin.getFullName();
            profilePicUrl = admin.getProfileImagePath() != null ? admin.getProfileImagePath() : profilePicUrl;
        }
        long lawyerCount = userService.countByRole(Role.LAWYER);
        long clientCount = userService.countByRole(Role.CLIENT);
        List<Users> lawyers = userService.findAllByRole(Role.LAWYER);
        List<Users>clients=userService.findAllByRole(Role.CLIENT);
        model.addAttribute("username", username);
        model.addAttribute("profilePicUrl", profilePicUrl);
        model.addAttribute("lawyerCount", lawyerCount);
        model.addAttribute("clientCount", clientCount);
        model.addAttribute("lawyers", lawyers);
       model.addAttribute("clients",clients);
        return "adminDashboard";
    }
    @GetMapping("/admin/removeLawyer/{id}")
    public String removeLawyer(@PathVariable Long id) {
        Users lawyer = userService.findById(id);
        if (lawyer != null && lawyer.getRole() == Role.LAWYER) {
            userService.delete(lawyer);
        }
        return "redirect:/adminDashboard";
    }

    @GetMapping("/admin/markFraud/{id}")
    public String markFraud(@PathVariable Long id) {
        Users lawyer = userService.findById(id);
        if (lawyer != null && lawyer.getRole() == Role.LAWYER) {
            lawyer.setFraudFlag(true); 
            userService.save(lawyer);
        }
        return "redirect:/adminDashboard";
    }
}
