package com.example.finance_dashboard.dtos;

import com.example.finance_dashboard.enums.RoleName;

public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private RoleName roleName;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public RoleName getRoleName() { return roleName; }
    public void setRoleName(RoleName roleName) { this.roleName = roleName; }
}