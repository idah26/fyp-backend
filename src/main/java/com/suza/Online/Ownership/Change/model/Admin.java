package com.suza.Online.Ownership.Change.model;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "admins")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Admin extends User {

    @Enumerated(EnumType.STRING)
    private Privilege privileges;

    public Admin(String fullName, String userName, String email, String phone, String password) {
        super();
        this.setFullName(fullName);
        this.setUserName(userName);
        this.setEmail(email);
        this.setPhone(phone);
        this.setPassword(password);
        this.setRole(Role.ADMIN);
        this.setAccountStatus(AccountStatus.ACTIVE);
        this.privileges = Privilege.FULL_ACCESS;
    }
}


