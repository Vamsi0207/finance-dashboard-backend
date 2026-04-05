package com.zorvyn.financedashboard.Entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class FinancialRecord {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // auto-generated primary key

    private Double amount;     // amount of transaction
    private String type;       // INCOME or EXPENSE
    private String category;   // e.g., Salary, Food, Rent
    private LocalDate date;    // date of transaction

    // each record belongs to a user
    // mapped via foreign key user_id in DB
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}