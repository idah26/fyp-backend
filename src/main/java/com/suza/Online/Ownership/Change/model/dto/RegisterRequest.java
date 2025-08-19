package com.suza.Online.Ownership.Change.model.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String nationalId;
    private String firstName;
    private String lastName;
    private String userName;
    private String email;
    private String phone;
    private String password;
    private String role;
}
