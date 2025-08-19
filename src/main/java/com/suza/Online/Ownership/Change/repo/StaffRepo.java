package com.suza.Online.Ownership.Change.repo;

import com.suza.Online.Ownership.Change.model.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffRepo extends JpaRepository<Staff, Long> {}