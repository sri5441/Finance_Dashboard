package com.example.finance_dashboard.Repositories;

import com.example.finance_dashboard.Entity.FinancialRecord;
import com.example.finance_dashboard.enums.RecordType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord,Long> {
    List<FinancialRecord> findByType(RecordType type);
    List<FinancialRecord> findByCategory(String category);
    List<FinancialRecord> findByRecordDateBetween(LocalDate startDate, LocalDate endDate);
    List<FinancialRecord> findTop5ByOrderByCreatedAtDesc();

    @Query("SELECT SUM(f.amount) FROM FinancialRecord f WHERE f.type = 'INCOME'")
    BigDecimal getTotalIncome();

    // Total expenses
    @Query("SELECT SUM(f.amount) FROM FinancialRecord f WHERE f.type = 'EXPENSE'")
    BigDecimal getTotalExpenses();

    // Category wise totals
    @Query("SELECT f.category, SUM(f.amount) FROM FinancialRecord f GROUP BY f.category")
    List<Object[]> getCategoryWiseTotals();

    // Recent activity (last 10 records)
    List<FinancialRecord> findTop10ByOrderByCreatedAtDesc();

    // Monthly trends
    @Query("SELECT MONTH(f.recordDate), SUM(f.amount), f.type FROM FinancialRecord f " +
            "WHERE YEAR(f.recordDate) = :year GROUP BY MONTH(f.recordDate), f.type")
    List<Object[]> getMonthlyTrends(@Param("year") int year);

    // Records between dates (for weekly trends)
    List<FinancialRecord> findByRecordDateBetweenOrderByRecordDateDesc(
            LocalDate startDate, LocalDate endDate);

}
