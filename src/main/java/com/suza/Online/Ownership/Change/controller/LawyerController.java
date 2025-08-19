package com.suza.Online.Ownership.Change.controller;

import com.suza.Online.Ownership.Change.model.Lawyer;
import com.suza.Online.Ownership.Change.service.LawyerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lawyers")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
@RequiredArgsConstructor
public class LawyerController {
    
    private final LawyerService lawyerService;
    
    @PostMapping(value = "/register", consumes = "application/json", produces = "application/json")
    public ResponseEntity<?> registerLawyer(@RequestBody Lawyer lawyer) {
        try {
            Lawyer createdLawyer = lawyerService.createLawyer(lawyer);
            return ResponseEntity.ok(createdLawyer);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Internal server error");
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Lawyer>> getAllLawyers() {
        List<Lawyer> lawyers = lawyerService.findAll();
        return ResponseEntity.ok(lawyers);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<Lawyer>> getActiveLawyers() {
        List<Lawyer> activeLawyers = lawyerService.findAllActiveLawyers();
        return ResponseEntity.ok(activeLawyers);
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<Lawyer> getLawyerByEmail(@PathVariable String email) {
        return lawyerService.findByEmail(email)
                .map(lawyer -> ResponseEntity.ok(lawyer))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/bar/{barNumber}")
    public ResponseEntity<Lawyer> getLawyerByBarNumber(@PathVariable String barNumber) {
        return lawyerService.findByBarNumber(barNumber)
                .map(lawyer -> ResponseEntity.ok(lawyer))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<List<Lawyer>> getLawyersBySpecialization(@PathVariable String specialization) {
        List<Lawyer> lawyers = lawyerService.findLawyersBySpecialization(specialization);
        return ResponseEntity.ok(lawyers);
    }
    
    @GetMapping("/experienced/{minYears}")
    public ResponseEntity<List<Lawyer>> getExperiencedLawyers(@PathVariable Integer minYears) {
        List<Lawyer> lawyers = lawyerService.findExperiencedLawyers(minYears);
        return ResponseEntity.ok(lawyers);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateLawyer(@PathVariable Long id, @RequestBody Lawyer lawyer) {
        try {
            Lawyer updatedLawyer = lawyerService.updateLawyer(id, lawyer);
            return ResponseEntity.ok(updatedLawyer);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PutMapping("/{id}/license-status")
    public ResponseEntity<?> updateLicenseStatus(@PathVariable Long id, @RequestParam Lawyer.LicenseStatus status) {
        try {
            Lawyer updatedLawyer = lawyerService.updateLicenseStatus(id, status);
            return ResponseEntity.ok(updatedLawyer);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLawyer(@PathVariable Long id) {
        try {
            lawyerService.deleteLawyer(id);
            return ResponseEntity.ok("Lawyer deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to delete lawyer");
        }
    }
    
    // Court Order related endpoints
    @GetMapping("/with-court-orders")
    public ResponseEntity<List<Lawyer>> getLawyersWithCourtOrders() {
        List<Lawyer> lawyers = lawyerService.findLawyersWithCourtOrders();
        return ResponseEntity.ok(lawyers);
    }
    
    @GetMapping("/minimum-cases/{minCases}")
    public ResponseEntity<List<Lawyer>> getLawyersWithMinimumCases(@PathVariable int minCases) {
        List<Lawyer> lawyers = lawyerService.findLawyersWithMinimumCases(minCases);
        return ResponseEntity.ok(lawyers);
    }
}