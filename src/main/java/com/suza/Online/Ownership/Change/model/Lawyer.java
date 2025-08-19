package com.suza.Online.Ownership.Change.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "lawyers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Lawyer extends User {
    
    @Column(name = "bar_number", unique = true, nullable = false)
    private String barNumber;
    
    @Column(name = "law_firm")
    private String lawFirm;
    
    @Column(name = "specialization")
    private String specialization;
    
    @Column(name = "years_of_experience")
    private Integer yearsOfExperience;
    
    @Column(name = "license_status")
    @Enumerated(EnumType.STRING)
    private LicenseStatus licenseStatus;
    
    @Column(name = "office_address")
    private String officeAddress;
    
    @Column(name = "professional_summary", length = 1000)
    private String professionalSummary;
    
    // Relationship with CourtOrder - One lawyer can handle multiple court orders
    @OneToMany(mappedBy = "lawyer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CourtOrder> courtOrders;
    
    public enum LicenseStatus {
        ACTIVE,
        SUSPENDED,
        REVOKED,
        PENDING_RENEWAL
    }
    
    // Constructor that calls User constructor
    public Lawyer(String fullName, String userName, String email, String phone, String password, 
                  String nationalId, User.AccountStatus accountStatus, User.Role role,
                  String barNumber, String lawFirm, String specialization, Integer yearsOfExperience,
                  LicenseStatus licenseStatus, String officeAddress, String professionalSummary) {
        super(null, fullName, userName, email, phone, password, accountStatus, nationalId, role);
        this.barNumber = barNumber;
        this.lawFirm = lawFirm;
        this.specialization = specialization;
        this.yearsOfExperience = yearsOfExperience;
        this.licenseStatus = licenseStatus;
        this.officeAddress = officeAddress;
        this.professionalSummary = professionalSummary;
    }
}