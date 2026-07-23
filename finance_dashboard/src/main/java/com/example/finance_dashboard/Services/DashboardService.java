package com.example.finance_dashboard.Services;

import com.example.finance_dashboard.Entity.FinancialRecord;
import com.example.finance_dashboard.Repositories.FinancialRecordRepository;
import com.example.finance_dashboard.dtos.response.Dashboard.DashboardSummaryResponseDto;
import com.example.finance_dashboard.dtos.response.Dashboard.MonthlyTrendDto;
import com.example.finance_dashboard.dtos.response.Dashboard.RecentActivityDto;
import com.example.finance_dashboard.enums.RecordType;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final FinancialRecordRepository financialRecordRepository;

    public DashboardService(FinancialRecordRepository financialRecordRepository) {
        this.financialRecordRepository = financialRecordRepository;
    }

    public DashboardSummaryResponseDto getDashboardSummary(int year) {

        BigDecimal totalIncome = financialRecordRepository.getTotalIncome();
        totalIncome = totalIncome != null ? totalIncome : BigDecimal.ZERO;

        BigDecimal totalExpenses = financialRecordRepository.getTotalExpenses();
        totalExpenses = totalExpenses != null ? totalExpenses : BigDecimal.ZERO;

        BigDecimal netBalance = totalIncome.subtract(totalExpenses);

        List<Object[]> categoryData = financialRecordRepository.getCategoryWiseTotals();
        Map<String, BigDecimal> categoryWiseTotals = new HashMap<>();
        for (Object[] row : categoryData) {
            categoryWiseTotals.put((String) row[0], (BigDecimal) row[1]);
        }

        List<FinancialRecord> recentRecords = financialRecordRepository.findTop10ByOrderByCreatedAtDesc();
        List<RecentActivityDto> recentActivity = recentRecords.stream()
                .map(this::mapToRecentActivityDto)
                .collect(Collectors.toList());

        List<Object[]> trendData = financialRecordRepository.getMonthlyTrends(year);
        List<MonthlyTrendDto> monthlyTrends = trendData.stream()
                .map(row -> new MonthlyTrendDto(
                        ((Number) row[0]).intValue(),
                        (BigDecimal) row[1],
                        RecordType.valueOf(row[2].toString())
                ))
                .collect(Collectors.toList());

        return new DashboardSummaryResponseDto(
                totalIncome,
                totalExpenses,
                netBalance,
                categoryWiseTotals,
                recentActivity,
                monthlyTrends
        );
    }

    private RecentActivityDto mapToRecentActivityDto(FinancialRecord record) {
        RecentActivityDto dto = new RecentActivityDto();
        dto.setId(record.getId());
        dto.setAmount(record.getAmount());
        dto.setType(record.getType());
        dto.setCategory(record.getCategory());
        dto.setRecordDate(record.getRecordDate());
        dto.setNote(record.getNote());
        if (record.getCreatedBy() != null) {
            dto.setCreatedByName(record.getCreatedBy().getName());
        }
        return dto;
    }
}