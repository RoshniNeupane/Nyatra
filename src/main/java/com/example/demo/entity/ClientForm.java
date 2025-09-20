//package com.example.demo.entity;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Pattern;
//import jakarta.validation.constraints.Size;
//
//public class ClientForm {
//
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private int Id;
//
//	
//
//	
//	@NotBlank(message = "Name is required")
//	@Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
//	private String fullName;
//
//    private String topic;
//
//  
//}


package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ClientForm {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int Id;

	

	
	@NotBlank(message = "Name is required")
	@Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
	private String fullName;

    private String topic;

  
}

