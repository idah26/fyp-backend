package com.suza.Online.Ownership.Change.controller;

import com.suza.Online.Ownership.Change.model.Admin;
import com.suza.Online.Ownership.Change.model.User;
import com.suza.Online.Ownership.Change.model.OwnershipChangeRequest;
import com.suza.Online.Ownership.Change.service.AdminService;
import com.suza.Online.Ownership.Change.service.UserService;
import com.suza.Online.Ownership.Change.service.OwnershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;
    private final UserService userService;
    private final OwnershipService ownershipService;

    @Autowired
    public AdminController(AdminService adminService, UserService userService, OwnershipService ownershipService) {
        this.adminService = adminService;
        this.userService = userService;
        this.ownershipService = ownershipService;
    }

    // Admin-only endpoints - require ADMIN role verification in frontend
    
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.findAll();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/applications")
    public ResponseEntity<List<OwnershipChangeRequest>> getAllApplications() {
        List<OwnershipChangeRequest> applications = ownershipService.findAll();
        return ResponseEntity.ok(applications);
    }

    @PutMapping("/applications/{id}/approve")
    public ResponseEntity<OwnershipChangeRequest> approveApplication(@PathVariable Long id) {
        OwnershipChangeRequest application = ownershipService.approveApplication(id);
        return ResponseEntity.ok(application);
    }

    @PutMapping("/applications/{id}/reject")
    public ResponseEntity<OwnershipChangeRequest> rejectApplication(@PathVariable Long id) {
        OwnershipChangeRequest application = ownershipService.rejectApplication(id);
        return ResponseEntity.ok(application);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/staff/create")
    public ResponseEntity<User> createStaffUser(@RequestBody User user) {
        user.setRole(User.Role.STAFF);
        User savedUser = userService.save(user);
        return ResponseEntity.ok(savedUser);
    }

    @GetMapping("/stats")
    public ResponseEntity<Object> getAdminStats() {
        // Create stats object with application counts, user counts, etc.
        return ResponseEntity.ok("Admin statistics endpoint");
    }

    // 🔒 SECURITY: Approve pending staff/admin accounts
    @GetMapping("/pending-users")
    public ResponseEntity<List<User>> getPendingUsers() {
        List<User> pendingUsers = userService.findByAccountStatus(User.AccountStatus.PENDING_APPROVAL);
        return ResponseEntity.ok(pendingUsers);
    }

    @PutMapping("/users/{id}/approve")
    public ResponseEntity<User> approveUser(@PathVariable Long id) {
        User user = userService.findById(id);
        if (user != null && user.getAccountStatus() == User.AccountStatus.PENDING_APPROVAL) {
            user.setAccountStatus(User.AccountStatus.ACTIVE);
            User updatedUser = userService.save(user);
            
            // Log approval for security audit
            System.out.println("🔒 SECURITY AUDIT: User " + user.getEmail() + 
                              " (" + user.getRole() + ") approved by admin. ID: " + user.getIdCardNumber());
            
            return ResponseEntity.ok(updatedUser);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/users/{id}/reject")
    public ResponseEntity<Void> rejectUser(@PathVariable Long id) {
        User user = userService.findById(id);
        if (user != null && user.getAccountStatus() == User.AccountStatus.PENDING_APPROVAL) {
            // For rejected registrations, delete the account
            userService.deleteById(id);
            
            // Log rejection for security audit
            System.out.println("🔒 SECURITY AUDIT: User " + user.getEmail() + 
                              " (" + user.getRole() + ") rejected by admin. ID: " + user.getIdCardNumber());
        }
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable Long id) {
        adminService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
