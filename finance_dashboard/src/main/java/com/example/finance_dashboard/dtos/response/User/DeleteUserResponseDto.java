package com.example.finance_dashboard.dtos.response.User;

import com.example.finance_dashboard.Entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeleteUserResponseDto {

    private Long id;
    private String name;
    private String email;



}