package com.example.finance_dashboard.controllers;

import com.example.finance_dashboard.Services.FinancialRecordService;
import com.example.finance_dashboard.dtos.request.FinancialRecord.CreateFinancialRecordRequestDto;
import com.example.finance_dashboard.dtos.request.FinancialRecord.UpdateFinancialRecordRequestDto;
import com.example.finance_dashboard.dtos.response.FinancialRecord.FinancialRecordResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/financial-records")
public class FinancialRecordController {

    private final FinancialRecordService financialRecordService;

    public FinancialRecordController(FinancialRecordService financialRecordService) {
        this.financialRecordService = financialRecordService;
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_ANALYST')")
    public ResponseEntity<FinancialRecordResponseDto> createFinancialRecord(
            @Valid @RequestBody CreateFinancialRecordRequestDto requestDto) {
        FinancialRecordResponseDto financialRecordResponseDto =
                financialRecordService.createFinancialRecord(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(financialRecordResponseDto);
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_ANALYST','ROLE_VIEWER')")
    public ResponseEntity<List<FinancialRecordResponseDto>> getAllFinancialRecords() {
        List<FinancialRecordResponseDto> financialRecordResponseDto =
                financialRecordService.getAllFinancialRecords();
        return ResponseEntity.ok(financialRecordResponseDto);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_ANALYST','ROLE_VIEWER')")
    public ResponseEntity<FinancialRecordResponseDto> getFinancialRecordById(
            @PathVariable Long id) {
        FinancialRecordResponseDto financialRecordResponseDto =
                financialRecordService.getFinancialRecordById(id);
        return ResponseEntity.ok(financialRecordResponseDto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_ANALYST')")
    public ResponseEntity<FinancialRecordResponseDto> updateFinancialRecord(
            @PathVariable Long id,
            @Valid @RequestBody UpdateFinancialRecordRequestDto requestDto) {
        FinancialRecordResponseDto financialRecordResponseDto =
                financialRecordService.updateFinancialRecord(id, requestDto);
        return ResponseEntity.ok(financialRecordResponseDto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteFinancialRecord(@PathVariable Long id) {
        financialRecordService.deleteFinancialRecord(id);
        return ResponseEntity.noContent().build();
    }
}