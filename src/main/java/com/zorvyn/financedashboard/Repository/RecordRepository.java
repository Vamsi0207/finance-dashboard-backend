package com.zorvyn.financedashboard.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.zorvyn.financedashboard.Entity.FinancialRecord;

@Repository
public interface RecordRepository extends JpaRepository<FinancialRecord, Long> {

    // fetch records based on type (INCOME / EXPENSE)
    List<FinancialRecord> findByType(String type);

    // fetch records for a specific category like Food, Rent, etc.
    List<FinancialRecord> findByCategory(String category);

    // used for date range filtering (useful for monthly/weekly views)
    List<FinancialRecord> findByDateBetween(LocalDate start, LocalDate end);

    // combined filter when both type and category are provided
    List<FinancialRecord> findByTypeAndCategory(String type, String category);

    // aggregate total income across all records
    @Query("SELECT SUM(r.amount) FROM FinancialRecord r WHERE r.type = 'INCOME'")
    Double totalIncome();

    // aggregate total expenses across all records
    @Query("SELECT SUM(r.amount) FROM FinancialRecord r WHERE r.type = 'EXPENSE'")
    Double totalExpense();
}