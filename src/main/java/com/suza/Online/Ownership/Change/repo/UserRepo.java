package com.suza.Online.Ownership.Change.repo;

import com.suza.Online.Ownership.Change.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {
    Optional<User> findByUserName(String userName);
    Optional<User> findByEmail(String email);
    
    // 🔒 SECURITY: Find users by account status
    List<User> findByAccountStatus(User.AccountStatus accountStatus);
    
    // Find pending staff/admin accounts
    List<User> findByAccountStatusAndRoleIn(User.AccountStatus status, List<User.Role> roles);
}
