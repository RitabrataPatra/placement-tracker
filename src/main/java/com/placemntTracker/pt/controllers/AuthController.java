package com.placemntTracker.pt.controllers;

import com.placemntTracker.pt.dtos.UserResponse;
import com.placemntTracker.pt.models.User;
import com.placemntTracker.pt.repositories.UserRepository;
import com.placemntTracker.pt.services.UserService;
import com.placemntTracker.pt.services.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000/")
public class AuthController {
    private final UserRepository userRepository;
    private final UserServiceImpl userServiceImpl;
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(
            @AuthenticationPrincipal OAuth2User oauthUser) {
        System.out.println("OAuth attributes: " + oauthUser.getAttributes());
        System.out.println("Email in /me: " + oauthUser.getAttribute("email"));
        if (oauthUser == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }



        String email = oauthUser.getAttribute("email");

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(oauthUser.getAttributes());
    }
}
