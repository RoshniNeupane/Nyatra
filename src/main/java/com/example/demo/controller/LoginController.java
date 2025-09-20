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
    String profilePicUrl = "/uploads/blank.jpeg";
    Users user = null;
    Role role = Role.CLIENT; 

    if (principal instanceof UserDetails userDetails) {
        String email = userDetails.getUsername();
        user = userService.findByEmail(email);
        if (user != null) {
            username = user.getFullName();
            profilePicUrl = (user.getProfileImagePath() != null && !user.getProfileImagePath().isEmpty())
                    ? user.getProfileImagePath()
                    : profilePicUrl;
            role = user.getRole() != null ? user.getRole() : Role.CLIENT;
            System.out.println("Normal user logged in: " + username + ", role: " + role);
        }
    } else if (principal instanceof OAuth2User oauthUser) {
        String email = oauthUser.getAttribute("email");
        String login = oauthUser.getAttribute("login");
        username = oauthUser.getAttribute("name");
        if (username == null) username = login;
        if (username == null) username = "OAuthUser";
        if (email == null || email.isEmpty()) {
            String uniquePart = (login != null) ? login : java.util.UUID.randomUUID().toString().substring(0, 8);
            email = uniquePart.toLowerCase() + "@oauthuser.com";
        }

        profilePicUrl = oauthUser.getAttribute("picture");
        if (profilePicUrl == null || profilePicUrl.isEmpty()) {
            profilePicUrl = oauthUser.getAttribute("avatar_url");
        }
        if (profilePicUrl == null || profilePicUrl.isEmpty()) {
            profilePicUrl = "/uploads/blank_profile.jpg";
        }

        user = userService.findByEmail(email);
        if (user == null) {
            user = new Users();
            user.setEmail(email);
            user.setFullName(username);
            user.setProfileImagePath(profilePicUrl);
            user.setRole(Role.CLIENT);
            userService.registerOAuthUser(user);
            System.out.println("Created new OAuth user: " + username + ", email: " + email);
        } else {
            System.out.println("Existing OAuth user logged in: " + username + ", email: " + email);
        }

        username = user.getFullName();
        profilePicUrl = user.getProfileImagePath();
        role = user.getRole() != null ? user.getRole() : Role.CLIENT;
    } else {
        System.out.println("Anonymous or unknown principal type");
    }

    boolean isAdmin = role == Role.ADMIN;

    model.addAttribute("username", username);
    model.addAttribute("profilePicUrl", profilePicUrl);
    model.addAttribute("isAdmin", isAdmin);
    model.addAttribute("user", user);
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
    
    @GetMapping("/MainPage")
    public String getMainpage() {
    	return "mainpage";
    }
    
}
