package com.example.demo.service;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Role;
import com.example.demo.entity.Users;
import com.example.demo.repository.UserRepository;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomOAuth2UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");
        String login = oAuth2User.getAttribute("login");

        if (email == null || email.isEmpty()) {
            email = (login != null ? login : UUID.randomUUID().toString().substring(0, 8)) + "@oauthuser.com";
        }

        Users user = userRepository.findByEmail(email);
        if (user == null) {
            user = new Users();
            user.setEmail(email);
            user.setFullName(name != null ? name : "OAuth User");
            user.setRole(Role.CLIENT); // Force CLIENT role
            user.setPassword(passwordEncoder.encode("OAuthUser123")); // temporary password

            String picture = oAuth2User.getAttribute("picture");
            if (picture == null) picture = oAuth2User.getAttribute("avatar_url");
            user.setProfileImagePath(picture != null ? picture : "/uploads/blank_profile.jpg");

            userRepository.save(user);
        } else {
            // enforce CLIENT role if existing user is not admin/lawyer
            if (user.getRole() != Role.ADMIN && user.getRole() != Role.LAWYER) {
                user.setRole(Role.CLIENT);
                userRepository.save(user);
            }
        }

        Map<String, Object> attributes = new HashMap<>(oAuth2User.getAttributes());
        attributes.put("email", email);

        return new DefaultOAuth2User(
            Collections.singleton(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())),
            attributes,
            "email"
        );
    }
}
