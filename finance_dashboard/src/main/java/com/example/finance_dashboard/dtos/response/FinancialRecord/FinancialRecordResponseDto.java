package com.example.finance_dashboard.dtos.response.FinancialRecord;

import com.example.finance_dashboard.enums.RecordType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancialRecordResponseDto {

    private Long id;
    private BigDecimal amount;
    private RecordType type;
    private String category;
    private LocalDate recordDate;
    private String note;
    private String createdByName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}