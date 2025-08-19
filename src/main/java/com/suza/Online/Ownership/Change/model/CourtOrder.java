package com.suza.Online.Ownership.Change.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class CourtOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String address;
    private String nationalId;
    private String reason;
    private String filePath; // for supporting documents
    private LocalDate requestDate;

    // Relationship with Lawyer - Many court orders can be handled by one lawyer
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lawyer_id")
    private Lawyer lawyer;

    @OneToOne(mappedBy = "courtOrder")
    private OwnershipChangeRequest ownershipChangeRequest;
}
