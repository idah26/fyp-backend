package com.suza.Online.Ownership.Change.repo;

import com.suza.Online.Ownership.Change.model.CourtOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourtOrderRepo extends JpaRepository<CourtOrder, Long> {
}
