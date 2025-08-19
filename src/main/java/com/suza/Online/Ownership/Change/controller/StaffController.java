package com.suza.Online.Ownership.Change.controller;

import com.suza.Online.Ownership.Change.model.OwnershipChangeRequest;
import com.suza.Online.Ownership.Change.service.StaffService;
import com.suza.Online.Ownership.Change.service.OwnershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    @Autowired
    private StaffService staffService;
    
    @Autowired
    private OwnershipService ownershipService;

    // Staff can view all requests but with limited actions compared to admin
    @GetMapping("/applications")
    public ResponseEntity<List<OwnershipChangeRequest>> getAllApplications() {
        List<OwnershipChangeRequest> applications = ownershipService.findAll();
        return ResponseEntity.ok(applications);
    }

    @GetMapping("/applications/pending")
    public ResponseEntity<List<OwnershipChangeRequest>> getPendingApplications() {
        List<OwnershipChangeRequest> pending = ownershipService.findByStatus("PENDING");
        return ResponseEntity.ok(pending);
    }

    @GetMapping("/applications/{id}")
    public ResponseEntity<OwnershipChangeRequest> getApplicationById(@PathVariable Long id) {
        OwnershipChangeRequest application = ownershipService.findById(id);
        if (application != null) {
            return ResponseEntity.ok(application);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/applications/{id}/review")
    public ResponseEntity<OwnershipChangeRequest> updateApplicationStatus(
            @PathVariable Long id, 
            @RequestParam String status,
            @RequestParam(required = false) String comments) {
        OwnershipChangeRequest updated = ownershipService.updateStatus(id, status);
        return ResponseEntity.ok(updated);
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

    @PutMapping("/applications/{id}/under-review")
    public ResponseEntity<OwnershipChangeRequest> markUnderReview(@PathVariable Long id) {
        OwnershipChangeRequest application = ownershipService.updateStatus(id, "UNDER_REVIEW");
        return ResponseEntity.ok(application);
    }

    @PutMapping("/applications/{id}/pending")
    public ResponseEntity<OwnershipChangeRequest> markPending(@PathVariable Long id) {
        OwnershipChangeRequest application = ownershipService.updateStatus(id, "PENDING");
        return ResponseEntity.ok(application);
    }

    @PostMapping("/applications")
    public ResponseEntity<OwnershipChangeRequest> submitApplication(@RequestBody OwnershipChangeRequest request) {
        OwnershipChangeRequest saved = staffService.saveRequest(request);
        return ResponseEntity.ok(saved);
    }

    // Staff can view their assigned tasks or workload
    @GetMapping("/workload")
    public ResponseEntity<Object> getStaffWorkload() {
        // Implementation for staff workload/assigned tasks
        return ResponseEntity.ok("Staff workload endpoint");
    }
}
