package com.suza.Online.Ownership.Change.repository;

import com.suza.Online.Ownership.Change.model.OwnershipChangeRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OwnershipChangeRequestRepo extends JpaRepository<OwnershipChangeRequest, Long> {
    List<OwnershipChangeRequest> findBySubmittedBy(String submittedBy);
    List<OwnershipChangeRequest> findByPaymentDone(boolean paymentDone);
    List<OwnershipChangeRequest> findByStatus(String status);
}
