package com.example.demo.controller;


import com.example.demo.entity.Profile;
import com.example.demo.entity.User;
import com.example.demo.service.AppService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final AppService appService;

    public ApiController(AppService appService) {
        this.appService = appService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> payload) {
        try {
            User user = appService.authenticate(payload.get("username"), payload.get("password"));
            return ResponseEntity.ok(Map.of(
                    "message", "Login successful",
                    "userId", user.getUserId(),
                    "username", user.getUsername()
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/profile/{userId}")
    public ResponseEntity<?> getProfile(@PathVariable Long userId) {
        try {
            return ResponseEntity.ok(appService.getProfileByUserId(userId));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/profile/{userId}")
    public ResponseEntity<?> createProfile(@PathVariable Long userId, @RequestBody Profile profile) {
        return ResponseEntity.ok(appService.saveProfile(userId, profile));
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        try {
            User createdUser = appService.registerUser(user);
            return ResponseEntity.status(201).body(Map.of(
                    "message", "Registration successful",
                    "userId", createdUser.getUserId(),
                    "username", createdUser.getUsername()
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(400).body(Map.of("error", e.getMessage()));
        }
    }
}
