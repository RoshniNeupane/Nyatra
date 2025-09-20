//package com.example.demo.controller;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//
//import jakarta.servlet.http.HttpServletRequest;
//
//
//	@Controller
//	public class LanguageController {
//
//	    @PostMapping("/change-language")
//	    public String changeLanguage(@RequestParam("lang") String lang, HttpServletRequest request) {
//	        String referer = request.getHeader("Referer");
//	        return "redirect:" + referer;
//	    }
//	}
//
//


package com.example.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;


	@Controller
	public class LanguageController {

	    @PostMapping("/change-language")
	    public String changeLanguage(@RequestParam("lang") String lang, HttpServletRequest request) {
	        String referer = request.getHeader("Referer");
	        return "redirect:" + referer;
	    }
	}



