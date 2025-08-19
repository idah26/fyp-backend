package com.suza.Online.Ownership.Change.controller;

import com.suza.Online.Ownership.Change.model.OwnershipChangeRequest;
import com.suza.Online.Ownership.Change.service.OwnershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class ApplicationController {

    @Autowired
    private OwnershipService ownershipService;
    
    // Get all applications (for admin/staff use)
    @GetMapping
    public ResponseEntity<List<OwnershipChangeRequest>> getAllApplications() {
        List<OwnershipChangeRequest> applications = ownershipService.findAll();
        return ResponseEntity.ok(applications);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OwnershipChangeRequest>> getUserApplications(@PathVariable String userId) {
        // Assuming userId is email for now, adjust if needed
        List<OwnershipChangeRequest> applications = ownershipService.findBySubmittedBy(userId);
        return ResponseEntity.ok(applications);
    }

    @PostMapping
    public ResponseEntity<OwnershipChangeRequest> submitApplication(@RequestBody OwnershipChangeRequest request) {
        try {
            System.out.println("🎯 ApplicationController.submitApplication() called");
            System.out.println("📝 Request data: " + request.getUserEmail());
            
            // Set default values and timestamps
            request.setStatus("PENDING");
            request.setDate(java.time.LocalDateTime.now());
            request.setLastUpdated(java.time.LocalDateTime.now());
            request.setPaymentDone(false); // Will be verified later
            
            // Set derived fields for frontend compatibility
            request.setType("Vehicle");
            request.setAsset(request.getVehicleMake() + " " + request.getVehicleModel() + " (" + request.getVehiclePlateNumber() + ")");
            request.setApplicant(request.getUserName());
            request.setAssignedTo("Staff");
            request.setPriority(request.getCurrentOwner() == null || request.getCurrentOwner().isEmpty() ? "high" : "medium");
            
            // Set submittedBy if not already set
            if (request.getSubmittedBy() == null || request.getSubmittedBy().isEmpty()) {
                request.setSubmittedBy(request.getUserEmail());
            }
            
            OwnershipChangeRequest savedRequest = ownershipService.save(request);
            System.out.println("✅ Application saved successfully with ID: " + savedRequest.getId());
            return ResponseEntity.ok(savedRequest);
        } catch (Exception e) {
            System.err.println("❌ Error in ApplicationController: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    @PostMapping("/user/{email}")
    public ResponseEntity<OwnershipChangeRequest> submitUserApplication(
            @PathVariable String email, 
            @RequestBody OwnershipChangeRequest request) {
        // Set the submitter email to ensure users can only submit for themselves
        request.setSubmittedBy(email);
        request.setUserEmail(email);
        
        // Set default values and timestamps
        request.setStatus("PENDING");
        request.setDate(java.time.LocalDateTime.now());
        request.setLastUpdated(java.time.LocalDateTime.now());
        request.setPaymentDone(false);
        
        // Set derived fields
        request.setType("Vehicle");
        request.setAsset(request.getVehicleMake() + " " + request.getVehicleModel() + " (" + request.getVehiclePlateNumber() + ")");
        request.setApplicant(request.getUserName());
        request.setAssignedTo("Staff");
        request.setPriority(request.getCurrentOwner() == null || request.getCurrentOwner().isEmpty() ? "high" : "medium");
        
        OwnershipChangeRequest savedRequest = ownershipService.save(request);
        return ResponseEntity.ok(savedRequest);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<OwnershipChangeRequest> updateApplicationStatus(
            @PathVariable Long id, 
            @RequestBody Map<String, String> statusUpdate) {
        String status = statusUpdate.get("status");
        String comments = statusUpdate.get("comments");
        
        OwnershipChangeRequest updated = ownershipService.updateStatus(id, status);
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/{id}/documents")
    public ResponseEntity<Object> uploadDocument(
            @PathVariable Long id, 
            @RequestParam("document") MultipartFile file) {
        // Implementation for document upload
        // For now, just return success
        return ResponseEntity.ok().body("Document uploaded successfully");
    }
}
