package com.zorvyn.financedashboard.Service;

import java.time.LocalDate;
import java.util.*;

import org.springframework.stereotype.Service;

import com.zorvyn.financedashboard.Entity.FinancialRecord;
import com.zorvyn.financedashboard.Repository.RecordRepository;

@Service
public class RecordService {
    private final RecordRepository repo;

    // constructor injection keeps dependencies explicit and easier to test
    public RecordService(RecordRepository repo){
        this.repo = repo;
    }

    // create a new financial record with basic validation
    public FinancialRecord create(FinancialRecord record){

        // ensure amount is valid before saving
        if(record.getAmount() == null || record.getAmount() <= 0){
            throw new RuntimeException("Amount must be positive");
        }

        // validate type to avoid inconsistent data in DB
        if(record.getType() == null || 
           (!record.getType().equals("INCOME") && !record.getType().equals("EXPENSE"))){
            throw new RuntimeException("Type must be INCOME or EXPENSE");
        }

        return repo.save(record);
    }

    // fetch all records
    public List<FinancialRecord> getAll(){
        return repo.findAll();
    }

    // fetch a record by id, throws error if not found
    public FinancialRecord getById(Long id){
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Record Not Found"));
    }

    // delete record by id
    public void delete(Long id){
        repo.deleteById(id);
    }

    // handles filtering logic based on optional parameters
    // priority is given when multiple params are provided
    public List<FinancialRecord> filter(
        String type,
        String category,
        LocalDate startDate,
        LocalDate endDate) {

        // if both type and category are provided, use combined query
        if (type != null && category != null) {
            return repo.findByTypeAndCategory(type, category);
        }

        // filter by type only
        if (type != null) {
            return repo.findByType(type);
        }

        // filter by category only
        if (category != null) {
            return repo.findByCategory(category);
        }

        // filter by date range
        if (startDate != null && endDate != null) {
            return repo.findByDateBetween(startDate, endDate);
        }

        // fallback: return all records if no filters are applied
        return repo.findAll();
    }

    // computes aggregated values for dashboard
    public Map<String, Double> getSummary() {

        Double income = repo.totalIncome();
        Double expense = repo.totalExpense();

        // handle null cases when no records exist
        if (income == null) income = 0.0;
        if (expense == null) expense = 0.0;

        Map<String, Double> map = new HashMap<>();
        map.put("totalIncome", income);
        map.put("totalExpense", expense);
        map.put("netBalance", income - expense);

        return map;
    }
}