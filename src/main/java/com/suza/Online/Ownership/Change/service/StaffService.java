package com.suza.Online.Ownership.Change.service;

import com.suza.Online.Ownership.Change.model.OwnershipChangeRequest;
import com.suza.Online.Ownership.Change.model.Staff;
import com.suza.Online.Ownership.Change.repo.StaffRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class StaffService {

    @Autowired
    private com.suza.Online.Ownership.Change.repository.OwnershipChangeRequestRepo repo;

    public List<OwnershipChangeRequest> getAllRequests() {
        return repo.findAll();
    }

    public OwnershipChangeRequest getById(Long id) {
        Optional<OwnershipChangeRequest> optional = repo.findById(id);
        return optional.orElse(null);
    }

    public OwnershipChangeRequest updateStatus(Long id, String newStatus) {
        OwnershipChangeRequest request = getById(id);
        if (request != null) {
            request.setStatus(newStatus);
            request.setLastUpdated(java.time.LocalDateTime.now());
            return repo.save(request);
        }
        return null;
    }

    public OwnershipChangeRequest saveRequest(OwnershipChangeRequest req) {
        req.setDate(java.time.LocalDateTime.now());
        req.setLastUpdated(java.time.LocalDateTime.now());
        return repo.save(req);
    }
}