package com.example.demo.controller;

import java.io.File;
import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.Users;
import com.example.demo.service.UserService;

@Controller
public class RequestController {

    private final UserService usersService;

    public RequestController(UserService usersService) {
        this.usersService = usersService;
    }

    @PostMapping("/submitRequest")
    public String submitRequest(@RequestParam("userName") String userName,
                                @RequestParam("topic") String topic,
                                @RequestParam("request") String requestDetails,
                                @RequestParam("nid") MultipartFile nidFile,
                                @RequestParam("casefile") MultipartFile caseFile,
                                @RequestParam("lawyerId") int lawyerId,
                                RedirectAttributes redirectAttributes) throws IOException {

        Users lawyer = usersService.findById(lawyerId);
        if (lawyer == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Lawyer not found!");
            return "redirect:/search";
        }

        // Save uploaded files
        String uploadsDir = System.getProperty("user.dir") + "/uploads/requests/";
        File uploadDirFile = new File(uploadsDir);
        if (!uploadDirFile.exists()) uploadDirFile.mkdirs();

        String nidPath = "";
        if (!nidFile.isEmpty()) {
            String nidFilename = System.currentTimeMillis() + "_" + nidFile.getOriginalFilename();
            nidFile.transferTo(new File(uploadsDir + nidFilename));
            nidPath = "/uploads/requests/" + nidFilename;
        }

        String casePath = "";
        if (!caseFile.isEmpty()) {
            String caseFilename = System.currentTimeMillis() + "_" + caseFile.getOriginalFilename();
            caseFile.transferTo(new File(uploadsDir + caseFilename));
            casePath = "/uploads/requests/" + caseFilename;
        }

        // TODO: Save request to DB or send as message to lawyer
        // You can create a Request entity with: userName, topic, requestDetails, nidPath, casePath, lawyerId

        redirectAttributes.addFlashAttribute("successMessage", "Your request has been sent to " + lawyer.getFullName());
        return "redirect:/search";
    }
}
