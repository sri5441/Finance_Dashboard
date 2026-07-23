package com.example.finance_dashboard.dtos.response.User;

import com.example.finance_dashboard.enums.RoleName;
import com.example.finance_dashboard.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {

    private Long id;
    private String name;
    private String email;
    private RoleName roleName;
    private UserStatus status;
    private LocalDateTime createdAt;
}