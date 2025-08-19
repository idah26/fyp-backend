package com.suza.Online.Ownership.Change.service;

import com.suza.Online.Ownership.Change.model.Lawyer;
import com.suza.Online.Ownership.Change.model.User;
import com.suza.Online.Ownership.Change.repo.LawyerRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LawyerService {
    
    private final LawyerRepo lawyerRepo;
    private final PasswordEncoder passwordEncoder;
    
    public Lawyer createLawyer(Lawyer lawyer) {
        // Check if bar number already exists
        if (lawyerRepo.existsByBarNumber(lawyer.getBarNumber())) {
            throw new RuntimeException("Bar number already exists");
        }
        
        // Check if email already exists
        if (lawyerRepo.existsByEmail(lawyer.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        
        // Encrypt password
        lawyer.setPassword(passwordEncoder.encode(lawyer.getPassword()));
        
        // Set default values
        lawyer.setRole(User.Role.USER); // Lawyers are users with special privileges
        lawyer.setAccountStatus(User.AccountStatus.PENDING_APPROVAL); // Require approval
        
        if (lawyer.getLicenseStatus() == null) {
            lawyer.setLicenseStatus(Lawyer.LicenseStatus.PENDING_RENEWAL);
        }
        
        return lawyerRepo.save(lawyer);
    }
    
    public Optional<Lawyer> findByEmail(String email) {
        return lawyerRepo.findByEmail(email);
    }
    
    public Optional<Lawyer> findByBarNumber(String barNumber) {
        return lawyerRepo.findByBarNumber(barNumber);
    }
    
    public List<Lawyer> findAllActiveLawyers() {
        return lawyerRepo.findByLicenseStatus(Lawyer.LicenseStatus.ACTIVE);
    }
    
    public List<Lawyer> findLawyersBySpecialization(String specialization) {
        return lawyerRepo.findActiveLawyersBySpecialization(specialization);
    }
    
    public List<Lawyer> findExperiencedLawyers(Integer minYears) {
        return lawyerRepo.findExperiencedActiveLawyers(minYears);
    }
    
    public Lawyer updateLawyer(Long id, Lawyer updatedLawyer) {
        return lawyerRepo.findById(id)
                .map(lawyer -> {
                    lawyer.setFullName(updatedLawyer.getFullName());
                    lawyer.setPhone(updatedLawyer.getPhone());
                    lawyer.setLawFirm(updatedLawyer.getLawFirm());
                    lawyer.setSpecialization(updatedLawyer.getSpecialization());
                    lawyer.setYearsOfExperience(updatedLawyer.getYearsOfExperience());
                    lawyer.setOfficeAddress(updatedLawyer.getOfficeAddress());
                    lawyer.setProfessionalSummary(updatedLawyer.getProfessionalSummary());
                    return lawyerRepo.save(lawyer);
                })
                .orElseThrow(() -> new RuntimeException("Lawyer not found"));
    }
    
    public Lawyer updateLicenseStatus(Long id, Lawyer.LicenseStatus status) {
        return lawyerRepo.findById(id)
                .map(lawyer -> {
                    lawyer.setLicenseStatus(status);
                    return lawyerRepo.save(lawyer);
                })
                .orElseThrow(() -> new RuntimeException("Lawyer not found"));
    }
    
    public void deleteLawyer(Long id) {
        lawyerRepo.deleteById(id);
    }
    
    public List<Lawyer> findAll() {
        return lawyerRepo.findAll();
    }
    
    // Court Order related methods
    public List<Lawyer> findLawyersWithCourtOrders() {
        return lawyerRepo.findLawyersWithCourtOrders();
    }
    
    public List<Lawyer> findLawyersWithMinimumCases(int minCases) {
        return lawyerRepo.findLawyersWithMinimumCases(minCases);
    }
}