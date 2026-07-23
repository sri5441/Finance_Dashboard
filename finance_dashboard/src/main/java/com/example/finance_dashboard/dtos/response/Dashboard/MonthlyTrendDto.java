package com.example.finance_dashboard.dtos.response.Dashboard;

import com.example.finance_dashboard.enums.RecordType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MonthlyTrendDto {
    private int month;
    private BigDecimal amount;
    private RecordType type;
}