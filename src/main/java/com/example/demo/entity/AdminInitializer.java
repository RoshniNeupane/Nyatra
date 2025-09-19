package com.example.demo.entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.demo.repository.UserRepository;



@Component
@Configuration
public class AdminInitializer  {

@Autowired
private UserRepository userRepository;

   
    @Bean
	ApplicationRunner initializeAdmin() {

    	return args -> {
			if (userRepository.count() == 0) {
				Users admin = new Users();
				admin.setFullName("Admin");
				admin.setGender("Female");
				admin.setPhoneNumber("+9779760010024");
				admin.setProfileImagePath("/uploads/blank_profile.jpg");
				admin.setEmail("admin@gmail.com");
				admin.setPassword(new BCryptPasswordEncoder().encode("admin123456789"));
				admin.setRole(Role.ADMIN);
				userRepository.save(admin);
//				System.out.println("Admin user created with email: neupaneroshni7@gmail.com");
			}
		};
}

}