package com.suza.Online.Ownership.Change.service;

import com.suza.Online.Ownership.Change.model.User;
import com.suza.Online.Ownership.Change.model.dto.LoginRequest;
import com.suza.Online.Ownership.Change.model.dto.RegisterRequest;
import com.suza.Online.Ownership.Change.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public User register(RegisterRequest request) {
        try {
            // Check if user already exists
            if (userRepo.findByEmail(request.getEmail()).isPresent()) {
                throw new RuntimeException("Email already exists");
            }
            
            User user = new User();
            user.setFullName(request.getFirstName() + " " + request.getLastName());
            user.setUserName(request.getUserName());
            user.setEmail(request.getEmail());
            user.setPhone(request.getPhone());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            
            // Set ID card number if provided
            if (request.getNationalId() != null && !request.getNationalId().trim().isEmpty()) {
                user.setIdCardNumber(request.getNationalId().trim());
            }
            
            // ⚠️ SECURITY: Role assignment with validation
            User.Role requestedRole = User.Role.USER; // Default to USER
            if (request.getRole() != null && !request.getRole().trim().isEmpty()) {
                try {
                    requestedRole = User.Role.valueOf(request.getRole().toUpperCase());
                } catch (IllegalArgumentException e) {
                    requestedRole = User.Role.USER; // Invalid role defaults to USER
                }
            }
            
            // 🔒 SECURITY CHECK: Staff and Admin require ID verification
            if (requestedRole == User.Role.STAFF || requestedRole == User.Role.ADMIN) {
                // Validate ID card number is provided and has minimum length
                if (user.getIdCardNumber() == null || user.getIdCardNumber().trim().length() < 8) {
                    throw new RuntimeException("Valid ID card number is required for staff/admin registration (minimum 8 characters)");
                }
                
                // Validate ID card format (adjust pattern based on your country)
                if (!isValidIdCardFormat(user.getIdCardNumber())) {
                    throw new RuntimeException("Invalid ID card number format. Use only letters and numbers.");
                }
                
                // ⚠️ TEMPORARY: Set account to ACTIVE immediately (no manual approval)
                user.setAccountStatus(User.AccountStatus.ACTIVE);
                user.setRole(requestedRole);
                
                // Log the attempt for security audit
                System.out.println("🔍 SECURITY AUDIT: " + requestedRole + " registration by " + 
                                   user.getEmail() + " with ID: " + user.getIdCardNumber() + " - APPROVED AUTOMATICALLY");
            } else {
                // Regular user registration - immediate activation
                user.setRole(User.Role.USER);
                user.setAccountStatus(User.AccountStatus.ACTIVE);
            }
            
            return userRepo.save(user);
        } catch (Exception e) {
            throw new RuntimeException("Registration failed: " + e.getMessage());
        }
    }
    
    /**
     * Validate ID card number format
     * Adjust this method based on your country's ID format
     */
    private boolean isValidIdCardFormat(String idCard) {
        // Example validation for different formats:
        // Tanzania: 20-digit National ID
        // Kenya: 8-digit ID
        // Generic: 8-20 digits/alphanumeric
        
        if (idCard == null || idCard.trim().isEmpty()) {
            return false;
        }
        
        // Remove spaces and hyphens for validation
        String cleanId = idCard.replaceAll("[\\s-]", "").trim();
        
        // Check length (8-20 characters)
        if (cleanId.length() < 8 || cleanId.length() > 20) {
            return false;
        }
        
        // Check if it contains only alphanumeric characters (both upper and lowercase)
        return cleanId.matches("^[A-Za-z0-9]+$");
    }

 public Optional<User> login(LoginRequest request) {
    Optional<User> userOptional = userRepo.findByEmail(request.getEmail());
    if (userOptional.isPresent()) {
        User user = userOptional.get();
        
        // Check password
        if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            // ⚠️ TEMPORARY: Skip account status checks for now
            // Account status validation disabled
            
            return Optional.of(user);
        }
    }
    return Optional.empty();
}

}
