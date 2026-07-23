package com.example.finance_dashboard.dtos;

import com.example.finance_dashboard.enums.RoleName;

public class LoginResponse {
    private String token;
    private RoleName roleName;
    private String email;

    public LoginResponse(String token, RoleName roleName, String email) {
        this.token = token;
        this.roleName = roleName;
        this.email = email;
    }

    public String getToken() { return token; }
    public RoleName getRoleName() { return roleName; }
    public String getEmail() { return email; }
}