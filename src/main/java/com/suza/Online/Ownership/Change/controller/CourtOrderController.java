package com.suza.Online.Ownership.Change.controller;

import com.suza.Online.Ownership.Change.model.CourtOrder;
import com.suza.Online.Ownership.Change.service.CourtOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/court-orders")
public class CourtOrderController {
    @Autowired
    private CourtOrderService courtOrderService;

    @PostMapping("/appl")
    public ResponseEntity<CourtOrder> createCourtOrder(@RequestBody CourtOrder courtOrder) {
        CourtOrder saved = courtOrderService.saveCourtOrder(courtOrder);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<CourtOrder>> getAllCourtOrders() {
        return ResponseEntity.ok(courtOrderService.getAllCourtOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourtOrder> getCourtOrderById(@PathVariable Long id) {
        Optional<CourtOrder> courtOrder = courtOrderService.getCourtOrderById(id);
        return courtOrder.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourtOrder(@PathVariable Long id) {
        courtOrderService.deleteCourtOrder(id);
        return ResponseEntity.noContent().build();
    }
}
