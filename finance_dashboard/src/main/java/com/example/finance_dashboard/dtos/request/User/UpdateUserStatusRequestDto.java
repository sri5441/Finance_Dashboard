package com.example.finance_dashboard.dtos.request.User;

import com.example.finance_dashboard.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUserStatusRequestDto {

    private UserStatus status;
}