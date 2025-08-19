package com.suza.Online.Ownership.Change.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OwnershipChangeRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transferType;
    private String userName;
    private String userPhone;
    private String userAddress;
    private String userEmail;

    private String currentOwner;
    private String newOwner;

    private String vehicleType;
    private String vehicleMake;
    private String vehicleModel;
    private String vehicleColor;
    private String vehiclePlateNumber;
    private String description;
    private String status;
    private LocalDateTime date; // ✅ Field inayokosekana
    private LocalDateTime lastUpdated;

    // Getters and setters
    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }


//    @Embedded
//    private Payment payment;

    private String paymentMethod;
    private String paymentAmount;
    private String paymentReference;

    private String documentPath;

    private boolean paymentDone;
    private String submittedBy;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "payment_id")
    private Payment payment;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "court_order_id")
    private CourtOrder courtOrder;

    private String type; // Vehicle, Property, etc.
    private String asset; // Asset name/description
    private String applicant; // Who submitted the request
    private String assignedTo; // Staff assigned
    private String priority; // high, medium, low
}
