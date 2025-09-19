//package com.example.demo.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.ModelAttribute;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//
//import com.example.demo.entity.Lawyer;
//import com.example.demo.service.LawyerService;
//import com.example.demo.service.LegalResourceService;
//
//@Controller
//@RequestMapping("/admin")
//public class AdminController {
//
//    @Autowired
//    private LawyerService lawyerService;
//
//    @Autowired
//    private LegalResourceService resourceService;
//
//    @GetMapping("/dashboard")
//    public String dashboard(Model model) {
//        model.addAttribute("pendingCount", lawyerService.getPendingLawyers().size());
//        model.addAttribute("acceptedCount", lawyerService.getAcceptedLawyers().size());
//        model.addAttribute("rejectedCount", lawyerService.getRejectedLawyers().size());
//        model.addAttribute("resourceCount", resourceService.getAllResources().size());
//
//        model.addAttribute("recentActivities", lawyerService.getPendingLawyers()); // or another activity list
//
//        return "admin-dashboard"; 
//    }
//
//    @PostMapping("/lawyers/accept")
//    public String acceptLawyer(@RequestParam Long lawyerId) {
//        lawyerService.acceptLawyer(lawyerId);
//        return "redirect:/admin/dashboard";
//    }
//
//    @PostMapping("/lawyers/reject")
//    public String rejectLawyer(@RequestParam Long lawyerId, @RequestParam String reason) {
//        lawyerService.rejectLawyer(lawyerId, reason);
//        return "redirect:/admin/dashboard";
//    }
//
//    @PostMapping("/lawyers/delete")
//    public String deleteLawyer(@RequestParam Long lawyerId) {
//        lawyerService.deleteLawyer(lawyerId);
//        return "redirect:/admin/dashboard";
//    }
//
//    @GetMapping("/lawyers/edit/{id}")
//    public String editLawyerForm(@PathVariable Long id, Model model) {
//        Lawyer lawyer = lawyerService.getLawyerById(id);
//        model.addAttribute("lawyer", lawyer);
//        return "edit-lawyer"; // modal or separate page
//    }
//
//    @PostMapping("/lawyers/edit")
//    public String updateLawyer(@ModelAttribute Lawyer lawyer) {
//        lawyerService.updateLawyer(lawyer);
//        return "redirect:/admin/dashboard";
//    }
//}
