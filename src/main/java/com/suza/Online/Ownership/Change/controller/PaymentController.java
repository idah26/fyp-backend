package com.suza.Online.Ownership.Change.controller;

import com.suza.Online.Ownership.Change.model.Payment;
import com.suza.Online.Ownership.Change.model.User;
import com.suza.Online.Ownership.Change.repo.PaymentRepo;
import com.suza.Online.Ownership.Change.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private  PaymentRepo paymentRepo;
    private  UserRepo userRepo;

    @PostMapping
    public ResponseEntity<?> makePayment(@RequestParam String username,
                                         @RequestBody Payment paymentRequest) {
        User user = userRepo.findByUserName(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Payment payment = new Payment();
//        payment.setAmount(paymentRequest.getAmount());
//        payment.setDateOfPayment(LocalDateTime.now().toLocalDate()); // ✅

//        payment.setUser(user);

        paymentRepo.save(payment);
        return ResponseEntity.ok("Payment successful");
    }

    @GetMapping("/{username}")
    public List<Payment> getPayments(@PathVariable String username) {
        User user = userRepo.findByUserName(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return paymentRepo.findAll().stream()
                .filter(p -> p.getUser().getId().equals(user.getId()))
                .collect(Collectors.toList());
    }
}

