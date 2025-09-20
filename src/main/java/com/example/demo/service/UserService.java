//package com.example.demo.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import com.example.demo.entity.Role;
//import com.example.demo.entity.Users;
//import com.example.demo.repository.UserRepository;
//
//@Service
//public class UserService implements UserDetailsService {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//    
//    public boolean registerUser(Users user) {
//        if (userRepository.findByEmail(user.getEmail()) != null) {
//            return false;
//        }
//
//        // Set default profile picture if none provided
//        if (user.getProfileImagePath() == null || user.getProfileImagePath().isEmpty()) {
//            user.setProfileImagePath("/uploads/blank_profile.jpg");
//        }
//
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//
//        // Default role is CLIENT if not set
//        if (user.getRole() == null) {
//            user.setRole(Role.CLIENT);
//        }
//
//        userRepository.save(user);
//        return true;
//    }
//    public List<Users> searchLawyers(String query) {
//        if (query == null || query.trim().isEmpty()) {
//           
//            return userRepository.findAll()
//                    .stream()
//                    .filter(u -> u.getRole() == Role.LAWYER)
//                    .toList();
//        }
//        return userRepository.searchLawyersByNameOrExpertise(query);
//    }
//    public Users findById(Long id) {
//        return userRepository.findById(id).orElse(null);
//    }
//    public void registerOAuthUser(Users user) {
//        if (userRepository.findByEmail(user.getEmail()) == null) {
//            if (user.getProfileImagePath() == null || user.getProfileImagePath().isEmpty()) {
//                user.setProfileImagePath("/uploads/blank_profile.jpg");
//            }
//            
//            if (user.getRole() == null) {
//                user.setRole(Role.CLIENT);
//            }
//
//            user.setPassword(passwordEncoder.encode("oauth_dummy_password"));
//
//            userRepository.save(user);
//        }
//    }
// 
//    public Users findByEmail(String email) {
//        return userRepository.findByEmail(email);
//    }
//    
//    @Override
//    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
//        Users user = userRepository.findByEmail(email);
//        if (user == null) {
//            throw new UsernameNotFoundException("User not found with email: " + email);
//        }
//
//        return org.springframework.security.core.userdetails.User
//                .withUsername(user.getEmail())
//                .password(user.getPassword())
//                .roles(user.getRole().name()) 
//                .build();
//    }
//}



package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Role;
import com.example.demo.entity.Users;
import com.example.demo.repository.UserRepository;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public boolean registerUser(Users user) {
        if (userRepository.findByEmail(user.getEmail()) != null) {
            return false;
        }

        // Set default profile picture if none provided
        if (user.getProfileImagePath() == null || user.getProfileImagePath().isEmpty()) {
            user.setProfileImagePath("/uploads/blank_profile.jpg");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Default role is CLIENT if not set
        if (user.getRole() == null) {
            user.setRole(Role.CLIENT);
        }

        userRepository.save(user);
        return true;
    }
    public List<Users> searchLawyers(String query) {
        if (query == null || query.trim().isEmpty()) {
           
            return userRepository.findAll()
                    .stream()
                    .filter(u -> u.getRole() == Role.LAWYER)
                    .toList();
        }
        return userRepository.searchLawyersByNameOrExpertise(query);
    }
   
    public void registerOAuthUser(Users user) {
        if (userRepository.findByEmail(user.getEmail()) == null) {
            if (user.getProfileImagePath() == null || user.getProfileImagePath().isEmpty()) {
                user.setProfileImagePath("/uploads/blank_profile.jpg");
            }
            
            if (user.getRole() == null) {
                user.setRole(Role.CLIENT);
            }

            user.setPassword(passwordEncoder.encode("oauth_dummy_password"));

            userRepository.save(user);
        }
    }
    public List<Users> findByRole(Role role) {
        return userRepository.findByRole(role);
    }

   
    public void save(Users user) {
        userRepository.save(user);
    }

   
    
    public long countByRole(Role role) {
        return userRepository.countByRole(role);
    }
    public List<Users> findAllByRole(Role role) {
        return userRepository.findAllByRole(role);
    }
    
    // Find user by ID
    public Users findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // Delete user
    public void delete(Users user) {
        userRepository.delete(user);
    }

    
    public Users findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Users user = userRepository.findByEmail(email);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with email: " + email);
        }

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole().name()) 
                .build();
    }
}

