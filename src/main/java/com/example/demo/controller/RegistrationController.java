////package com.example.demo.controller;
////
////import java.io.File;
////import java.io.IOException;
////
////import org.springframework.stereotype.Controller;
////import org.springframework.ui.Model;
////import org.springframework.web.bind.annotation.GetMapping;
////import org.springframework.web.bind.annotation.ModelAttribute;
////import org.springframework.web.bind.annotation.PostMapping;
////import org.springframework.web.bind.annotation.RequestParam;
////import org.springframework.web.multipart.MultipartFile;
////
////import com.example.demo.entity.Role;
////import com.example.demo.entity.Users;
////import com.example.demo.service.UserService;
////
////@Controller
////public class RegistrationController {
////
////    private final UserService userService;
////
////    public RegistrationController(UserService userService) {
////        this.userService = userService;
////    }
////
////    @GetMapping("/register")
////    public String registerForm(Model model) {
////        model.addAttribute("user", new Users()); 
////        return "register";
////    }
////
////    @PostMapping("/register")
////    public String register(@ModelAttribute Users user,
////                           @RequestParam("image") MultipartFile imageFile,
////                           @RequestParam(value = "lawyerDoc", required = false) MultipartFile lawyerDoc,
////                           @RequestParam("role") String role,
////                           Model model) {
////
////        if (userService.findByEmail(user.getEmail()) != null) {
////            model.addAttribute("error", "User with this email already exists.");
////            return "register";
////        }
////
////        String uploadsDir = System.getProperty("user.dir") + "/uploads/";
////        File uploadDirFile = new File(uploadsDir);
////        if (!uploadDirFile.exists()) {
////            uploadDirFile.mkdirs();  
////        }
////
////        try {
////            if (!imageFile.isEmpty()) {
////                String profileFilename = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
////                String profileFilePath = uploadsDir + profileFilename;
////                imageFile.transferTo(new File(profileFilePath));
////                user.setProfileImagePath("/uploads/" + profileFilename);
////            }
////            if ("LAWYER".equalsIgnoreCase(role) && lawyerDoc != null && !lawyerDoc.isEmpty()) {
////                String docFilename = System.currentTimeMillis() + "_" + lawyerDoc.getOriginalFilename();
////                String docFilePath = uploadsDir + docFilename;
////                lawyerDoc.transferTo(new File(docFilePath));
////                user.setLawyerDocPath("/uploads/" + docFilename); // Users entity must have this field
////            }
////
////        } catch (IOException e) {
////            e.printStackTrace();
////            model.addAttribute("error", "File upload failed!");
////            return "register";
////        }
////        if ("LAWYER".equalsIgnoreCase(role)) {
////            user.setRole(Role.LAWYER);
////        } else {
////            user.setRole(Role.CLIENT);
////        }
////
////        userService.registerUser(user);
////        return "redirect:/login";
////    }
////}
//
//package com.example.demo.controller;
//
//import java.io.File;
//import java.io.IOException;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.ModelAttribute;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.example.demo.entity.Role;
//import com.example.demo.entity.Users;
//import com.example.demo.service.UserService;
//
//@Controller
//public class RegistrationController {
//
//    private final UserService userService;
//
//    public RegistrationController(UserService userService) {
//        this.userService = userService;
//    }
//
//    @GetMapping("/register")
//    public String registerForm(Model model) {
//        model.addAttribute("user", new Users()); 
//        return "register";
//    }
//
//    @PostMapping("/register")
//    public String register(@ModelAttribute Users user,
//                           @RequestParam("image") MultipartFile imageFile,
//                           @RequestParam(value = "lawyerDoc", required = false) MultipartFile lawyerDoc,
//                           @RequestParam("role") String role,
//                           Model model) {
//
//        if (userService.findByEmail(user.getEmail()) != null) {
//            model.addAttribute("error", "User with this email already exists.");
//            return "register";
//        }
//
//        String uploadsDir = System.getProperty("user.dir") + "/uploads/";
//        File uploadDirFile = new File(uploadsDir);
//        if (!uploadDirFile.exists()) {
//            uploadDirFile.mkdirs();  
//        }
//
//        try {
//            if (!imageFile.isEmpty()) {
//                String profileFilename = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
//                String profileFilePath = uploadsDir + profileFilename;
//                imageFile.transferTo(new File(profileFilePath));
//                user.setProfileImagePath("/uploads/" + profileFilename);
//            }
//            if ("LAWYER".equalsIgnoreCase(role) && lawyerDoc != null && !lawyerDoc.isEmpty()) {
//                String docFilename = System.currentTimeMillis() + "_" + lawyerDoc.getOriginalFilename();
//                String docFilePath = uploadsDir + docFilename;
//                lawyerDoc.transferTo(new File(docFilePath));
//                user.setLawyerDocPath("/uploads/" + docFilename); // Users entity must have this field
//            }
//
//        } catch (IOException e) {
//            e.printStackTrace();
//            model.addAttribute("error", "File upload failed!");
//            return "register";
//        }
//        if ("LAWYER".equalsIgnoreCase(role)) {
//            user.setRole(Role.LAWYER);
//        } else {
//            user.setRole(Role.CLIENT);
//        }
//
//        userService.registerUser(user);
//        return "redirect:/login";
//    }
//}
//
package com.example.demo.controller;

import java.io.File;
import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.entity.Role;
import com.example.demo.entity.Users;
import com.example.demo.service.UserService;

@Controller
public class RegistrationController {

    private final UserService userService;

    public RegistrationController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new Users()); 
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute Users user,
                           @RequestParam("image") MultipartFile imageFile,
                           @RequestParam(value = "lawyerDoc", required = false) MultipartFile lawyerDoc,
                           @RequestParam("role") String role,
                           Model model) {

        if (userService.findByEmail(user.getEmail()) != null) {
            model.addAttribute("error", "User with this email already exists.");
            return "register";
        }

        String uploadsDir = System.getProperty("user.dir") + "/uploads/";
        File uploadDirFile = new File(uploadsDir);
        if (!uploadDirFile.exists()) {
            uploadDirFile.mkdirs();  
        }

        try {
            if (!imageFile.isEmpty()) {
                String profileFilename = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
                String profileFilePath = uploadsDir + profileFilename;
                imageFile.transferTo(new File(profileFilePath));
                user.setProfileImagePath("/uploads/" + profileFilename);
            }
            if ("LAWYER".equalsIgnoreCase(role) && lawyerDoc != null && !lawyerDoc.isEmpty()) {
                String docFilename = System.currentTimeMillis() + "_" + lawyerDoc.getOriginalFilename();
                String docFilePath = uploadsDir + docFilename;
                lawyerDoc.transferTo(new File(docFilePath));
                user.setLawyerDocPath("/uploads/" + docFilename); 
            }

        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "File upload failed!");
            return "register";
        }
        if ("LAWYER".equalsIgnoreCase(role)) {
            user.setRole(Role.LAWYER);
        } else {
            user.setRole(Role.CLIENT);
        }

        userService.registerUser(user);
        return "redirect:/login";
    }
    
    

    
}
