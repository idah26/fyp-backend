package com.suza.Online.Ownership.Change.service;

import com.suza.Online.Ownership.Change.model.User;
import com.suza.Online.Ownership.Change.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepo userRepo;

    @Autowired
    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    // Create or Register user (hash password before saving)
    @Autowired
    private org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    public User save(User user) {
        // Hash password if not already hashed
        if (user.getPassword() != null && !user.getPassword().startsWith("$2a$")) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        return userRepo.save(user);
    }

    // Update existing user
    public User update(Long id, User updatedUser) {
        return userRepo.findById(id).map(user -> {
            user.setFullName(updatedUser.getFullName());
            user.setEmail(updatedUser.getEmail());
            user.setPhone(updatedUser.getPhone());
            user.setPassword(updatedUser.getPassword()); // already plain or encoded as needed
            user.setRole(updatedUser.getRole());
            return userRepo.save(user);
        }).orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    // Find by ID (Optional)
    public Optional<User> findByIdOptional(Long id) {
        return userRepo.findById(id);
    }
    
    // Find by ID (direct)
    public User findById(Long id) {
        return userRepo.findById(id).orElse(null);
    }

    // Find all users
    public List<User> findAll() {
        return userRepo.findAll();
    }
    
    // 🔒 SECURITY: Find users by account status
    public List<User> findByAccountStatus(User.AccountStatus status) {
        return userRepo.findByAccountStatus(status);
    }

    // Delete user by ID
    public void deleteById(Long id) {
        userRepo.deleteById(id);
    }

    // Find by username
    public Optional<User> findByUsername(String username) {
        return userRepo.findByUserName(username);
    }

    // Find by email
    public User findByEmail(String email) {
        return userRepo.findByEmail(email).orElse(null);
    }
}
