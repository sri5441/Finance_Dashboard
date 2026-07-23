package com.example.finance_dashboard.dtos.request.FinancialRecord;

import com.example.finance_dashboard.enums.RecordType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateFinancialRecordRequestDto {

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    private BigDecimal amount;

    @NotNull(message = "Type is required")
    private RecordType type;

    @NotBlank(message = "Category is required")
    private String category;

    @NotNull(message = "Record date is required")
    private LocalDate recordDate;

    private String note;   // optional, no validation needed

    @NotNull(message = "Created by user id is required")
    private Long createdByUserId;
}