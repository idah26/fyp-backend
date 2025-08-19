package com.suza.Online.Ownership.Change.model;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)  // or SINGLE_TABLE or TABLE_PER_CLASS
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String userName;
    private String email;
    private String phone;
    
    // ID card number for staff/admin verification
    private String idCardNumber;
    
    // Status for pending approval (for staff/admin registrations)
    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus = AccountStatus.ACTIVE;
    
    @JsonIgnore
    private String password;
    
    @Enumerated(EnumType.STRING)
    private Role role;

    public enum Role {
        USER, STAFF, ADMIN
    }
    
    public enum AccountStatus {
        ACTIVE, PENDING_APPROVAL, SUSPENDED
    }

    // Custom getter to return role as lowercase string for frontend
    @JsonProperty("role")
    public String getRoleAsString() {
        return role != null ? role.name().toLowerCase() : null;
    }

    // Method to check if user has specific role
    public boolean hasRole(Role role) {
        return this.role == role;
    }

    // Method to check if user has any of the specified roles
    public boolean hasAnyRole(Role... roles) {
        if (this.role == null) return false;
        for (Role role : roles) {
            if (this.role == role) return true;
        }
        return false;
    }

    // Method to check role hierarchy (admin > staff > user)
    public boolean hasRoleOrHigher(Role minimumRole) {
        if (this.role == null) return false;
        
        switch (minimumRole) {
            case USER:
                return true; // All roles can access user-level features
            case STAFF:
                return this.role == Role.STAFF || this.role == Role.ADMIN;
            case ADMIN:
                return this.role == Role.ADMIN;
            default:
                return false;
        }
    }
}
