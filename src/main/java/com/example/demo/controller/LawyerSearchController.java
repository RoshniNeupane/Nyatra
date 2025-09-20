//package com.example.demo.controller;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//
//import com.example.demo.entity.Users;
//import com.example.demo.service.UserService;
//
//@Controller
//public class LawyerSearchController {
//
//    private final UserService usersService;
//
//    public LawyerSearchController(UserService usersService) {
//        this.usersService = usersService;
//    }
//
//    // Search lawyers by name/expertise
//    @GetMapping("/search")
//    public String searchLawyers(@RequestParam(value = "query", required = false) String query, Model model) {
//        List<Users> lawyers = usersService.searchLawyers(query);
//        if (lawyers == null) lawyers = new ArrayList<>();
//        model.addAttribute("lawyers", lawyers);
//        model.addAttribute("searchQuery", query);
//        return "lawyers"; // Search results page
//    }
// // Show request form for a specific lawyer
//    @GetMapping("/request")
//    public String showRequestForm(@RequestParam("lawyerId") Long lawyerId, Model model) {
//        Users lawyer = usersService.findById(lawyerId); // use Optional
//        if (lawyer == null) {
//            return "redirect:/search";
//        }
//        model.addAttribute("lawyer", lawyer);
//        return "request-form"; 
//    }
//
//}

package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Users;
import com.example.demo.service.UserService;

@Controller
public class LawyerSearchController {

    private final UserService usersService;

    public LawyerSearchController(UserService usersService) {
        this.usersService = usersService;
    }
    @GetMapping("/search")
    public String searchLawyers(@RequestParam(value = "query", required = false) String query, Model model) {
        List<Users> lawyers = usersService.searchLawyers(query);
        if (lawyers == null) lawyers = new ArrayList<>();
        model.addAttribute("lawyers", lawyers);
        model.addAttribute("searchQuery", query);
        return "lawyers"; 
    }
    @GetMapping("/request")
    public String showRequestForm(@RequestParam("lawyerId") Long lawyerId, Model model) {
        Users lawyer = usersService.findById(lawyerId); 
        if (lawyer == null) {
            return "redirect:/search";
        }
        model.addAttribute("lawyer", lawyer);
        return "request-form"; 
    }

}

