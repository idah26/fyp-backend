package com.suza.Online.Ownership.Change.service;

import com.suza.Online.Ownership.Change.model.CourtOrder;
import com.suza.Online.Ownership.Change.repo.CourtOrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourtOrderService {
    @Autowired
    private CourtOrderRepo courtOrderRepo;

    public CourtOrder saveCourtOrder(CourtOrder courtOrder) {
        return courtOrderRepo.save(courtOrder);
    }

    public List<CourtOrder> getAllCourtOrders() {
        return courtOrderRepo.findAll();
    }

    public Optional<CourtOrder> getCourtOrderById(Long id) {
        return courtOrderRepo.findById(id);
    }

    public void deleteCourtOrder(Long id) {
        courtOrderRepo.deleteById(id);
    }
}
