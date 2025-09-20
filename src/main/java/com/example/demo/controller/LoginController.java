package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Role;
import com.example.demo.entity.Users;
import com.example.demo.service.ClientRequestService;
import com.example.demo.service.LawyerService;
import com.example.demo.service.UserService;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @Autowired
    private ClientRequestService clientRequestService;
@Autowired
private LawyerService lawyerService;
    @GetMapping("/dashboard")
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

            if (role == Role.LAWYER) {
                model.addAttribute("lawyer", user);
                model.addAttribute("pendingRequests", clientRequestService.getPendingRequestsForLawyer(user));
            }
        }

        model.addAttribute("username", username);
        model.addAttribute("profilePicUrl", profilePicUrl);
        model.addAttribute("role", role);

        if (role == Role.ADMIN) return "adminDashboard";
        else if (role == Role.LAWYER) return "lawyerDashboard";
        else return "dashboard"; 
    }

    @GetMapping("/postLogin")
    public String postLoginRedirect(Authentication authentication) {
        if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return "redirect:/adminDashboard";
        } else if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_LAWYER"))) {
            return "redirect:/lawyerDashboard";
        } else {
            return "redirect:/dashboard"; 
        }
    }

    @GetMapping("/login")
    public String loginPage(@RequestParam(value = "error", required = false) String error, Model model) {
        if (error != null) model.addAttribute("error", "Invalid email or password.");
        return "login";
    }
}
