package com.suza.Online.Ownership.Change.controller;

import com.suza.Online.Ownership.Change.model.User;
import com.suza.Online.Ownership.Change.model.dto.LoginRequest;
import com.suza.Online.Ownership.Change.model.dto.RegisterRequest;
import com.suza.Online.Ownership.Change.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            User user = authService.register(request);
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Internal server error");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        return authService.login(request)
                .<ResponseEntity<?>>map(user -> {
                
                    Map<String, Object> response = new HashMap<>();
                    response.put("user", user);
                    response.put("redirectPath", getRedirectPath(user));
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> ResponseEntity.status(401).body("Invalid credentials"));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        return ResponseEntity.ok().body("Logged out successfully");
    }

    private String getRedirectPath(User user) {
        switch (user.getRole()) {
            case ADMIN:
                return "/admin-dashboard";
            case STAFF:
                return "/staff-dashboard";
            case USER:
            default:
                return "/user-dashboard";
        }
    }
}
