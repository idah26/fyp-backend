package com.suza.Online.Ownership.Change.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "staffs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Staff extends User {

    private String department;
    private String position;

    @OneToOne(mappedBy = "staff", cascade = CascadeType.ALL)
    private Payment payment;


}