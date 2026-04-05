package com.zorvyn.financedashboard.Controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.zorvyn.financedashboard.Entity.FinancialRecord;
import com.zorvyn.financedashboard.Service.RecordService;

@RestController
@RequestMapping("/records")
public class RecordController {
    
     private final RecordService service;

     // constructor injection for better testability and cleaner design
     public RecordController(RecordService service) {
        this.service = service;
    }

    // create a new financial record
    // only ADMIN and ANALYST are allowed to create records
    @PostMapping
    public FinancialRecord create(
        @RequestBody FinancialRecord record,
        @RequestHeader String role) {

        if (!(role.equals("ADMIN") || role.equals("ANALYST"))) {
            throw new RuntimeException("Access denied");
        }

        return service.create(record);
    }

    // fetch all records (no restriction here)
    @GetMapping
    public List<FinancialRecord> getAll() {
        return service.getAll();
    }

    // fetch a specific record by id
    @GetMapping("/{id}")
    public FinancialRecord getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // delete record by id
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Record deleted successfully";
    }

    // filter records based on optional parameters like type, category, or date range
    // VIEWER is restricted from using filters
    @GetMapping("/filter")
    public List<FinancialRecord> filter(
        @RequestParam(required = false) String type,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) LocalDate startDate,
        @RequestParam(required = false) LocalDate endDate,
        @RequestHeader String role) {

        if (role.equals("VIEWER")) {
            throw new RuntimeException("Access denied");
        }

        return service.filter(type, category, startDate, endDate);
    }

    // returns aggregated data like total income, expenses, and balance
    // restricted for VIEWER since it's considered analytical data
    @GetMapping("/summary")
    public Map<String, Double> summary(@RequestHeader String role) {

        if (role.equals("VIEWER")) {
            throw new RuntimeException("Access denied");
        }

        return service.getSummary();
    }
}