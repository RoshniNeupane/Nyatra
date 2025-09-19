//package com.example.demo.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//
//import com.example.demo.entity.Lawyer;
//import com.example.demo.service.LawyerService;
//
//@Controller
//public class LawyerSearchController {
//
//    @Autowired
//    private LawyerService lawyerService;
//
//    @GetMapping("/searchLawyers")
//    public String searchLawyers(
//            @RequestParam("query") String query,
//            @RequestParam(value = "experience", required = false) Integer experience,
//            Model model) {
//
//        List<Lawyer> results = lawyerService.searchLawyers(query, experience);
//
//        model.addAttribute("searchQuery", query);
//        model.addAttribute("experienceFilter", experience);
//        model.addAttribute("results", results);
//
//        return "lawyerSearchResults"; // Thymeleaf template
//    }
//}
