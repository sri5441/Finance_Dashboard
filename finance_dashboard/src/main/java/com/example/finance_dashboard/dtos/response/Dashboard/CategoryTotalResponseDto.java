package com.example.finance_dashboard.dtos.response.Dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryTotalResponseDto {

    private String category;
    private BigDecimal totalAmount;
}