package com.suza.Online.Ownership.Change.service;

import com.suza.Online.Ownership.Change.model.Payment;
import com.suza.Online.Ownership.Change.repo.PaymentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {
    @Autowired

    private final PaymentRepo paymentRepo;

    public PaymentService(PaymentRepo paymentRepo) {
        this.paymentRepo = paymentRepo;
    }

    public Payment save(Payment payment) {
        return paymentRepo.save(payment);
    }

    public List<Payment> getAll() {
        return paymentRepo.findAll();
    }

    public Optional<Payment> getById(Long id) {
        return paymentRepo.findById(id);
    }

    public Payment update(Long id, Payment updatedPayment) {
        return paymentRepo.findById(id).map(payment -> {
            payment.setAmount(updatedPayment.getAmount());
            payment.setPaymentDate(updatedPayment.getPaymentDate());
            payment.setReferenceNumber(updatedPayment.getReferenceNumber());
            return paymentRepo.save(payment);
        }).orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
    }

    public void delete(Long id) {
        paymentRepo.deleteById(id);
    }
}