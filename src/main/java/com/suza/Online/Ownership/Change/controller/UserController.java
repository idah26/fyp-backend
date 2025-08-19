package com.suza.Online.Ownership.Change.controller;

import com.suza.Online.Ownership.Change.model.User;
import com.suza.Online.Ownership.Change.model.OwnershipChangeRequest;
import com.suza.Online.Ownership.Change.service.UserService;
import com.suza.Online.Ownership.Change.service.OwnershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final OwnershipService ownershipService;

    @Autowired
    public UserController(UserService userService, OwnershipService ownershipService) {
        this.userService = userService;
        this.ownershipService = ownershipService;
    }

    
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
    
        if (user.getRole() == null) {
            user.setRole(User.Role.USER);
        }
        User savedUser = userService.save(user);
        return ResponseEntity.ok(savedUser);
    }


    @GetMapping("/{email}/applications")
    public ResponseEntity<List<OwnershipChangeRequest>> getUserApplications(@PathVariable String email) {
        List<OwnershipChangeRequest> applications = ownershipService.findBySubmittedBy(email);
        return ResponseEntity.ok(applications);
    }

    @PostMapping("/{email}/applications")
    public ResponseEntity<OwnershipChangeRequest> submitApplication(
            @PathVariable String email, 
            @RequestBody OwnershipChangeRequest request) {
        
        request.setSubmittedBy(email);
        OwnershipChangeRequest savedRequest = ownershipService.save(request);
        return ResponseEntity.ok(savedRequest);
    }

    @GetMapping("/{email}/profile")
    public ResponseEntity<User> getUserProfile(@PathVariable String email) {
        User user = userService.findByEmail(email);
        if (user != null) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{email}/profile")
    public ResponseEntity<User> updateUserProfile(@PathVariable String email, @RequestBody User updatedUser) {
        User existingUser = userService.findByEmail(email);
        if (existingUser != null) {
    
            updatedUser.setRole(existingUser.getRole());
            updatedUser.setId(existingUser.getId());
            updatedUser.setEmail(email); // Ensure email doesn't change
            User savedUser = userService.save(updatedUser);
            return ResponseEntity.ok(savedUser);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        // Ensure role is set to USER if not provided
        if (user.getRole() == null) {
            user.setRole(User.Role.USER);
        }
        User savedUser = userService.save(user);
        return ResponseEntity.ok(savedUser);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        User existingUser = userService.findById(id);
        if (existingUser != null) {
            updatedUser.setId(id);
            User savedUser = userService.save(updatedUser);
            return ResponseEntity.ok(savedUser);
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<User> toggleUserStatus(@PathVariable Long id, @RequestBody Map<String, String> statusUpdate) {
        User user = userService.findById(id);
        if (user != null) {
            // You can add a status field to User model if needed
            // For now, just return the user
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.notFound().build();
    }
}
