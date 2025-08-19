package com.suza.Online.Ownership.Change.controller;

import com.suza.Online.Ownership.Change.model.OwnershipChangeRequest;
import com.suza.Online.Ownership.Change.model.dto.OwnershipRequestDto;
import com.suza.Online.Ownership.Change.service.OwnershipService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/ownership")
@RequiredArgsConstructor
public class OwnershipController {

    private final OwnershipService ownershipService;

    @PostMapping(value = "/apply", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<OwnershipChangeRequest> apply(
            @RequestPart("data") OwnershipRequestDto dto,
            @RequestPart(value = "courtOrder", required = false) MultipartFile file,
            Principal principal
    ) throws IOException {
        System.out.println("⚠️ OwnershipController.apply() called - This should NOT be called for JSON requests!");
        System.out.println("📝 Principal: " + principal);
        
        // Handle null principal gracefully
        String submittedBy = (principal != null) ? principal.getName() : "anonymous";
        OwnershipChangeRequest request = ownershipService.submitRequest(dto, file, submittedBy);
        return ResponseEntity.ok(request);
    }

    @GetMapping("/my-requests")
    public ResponseEntity<List<OwnershipChangeRequest>> getMyRequests(Principal principal) {
        return ResponseEntity.ok(ownershipService.findBySubmittedBy(principal.getName()));
    }

    // Optional admin endpoint
    @GetMapping("/all")
    // @PreAuthorize("hasAuthority('ADMIN')") // enable if using Spring Security
    public ResponseEntity<List<OwnershipChangeRequest>> getAllRequests() {
        return ResponseEntity.ok(ownershipService.findAll());
    }
}
