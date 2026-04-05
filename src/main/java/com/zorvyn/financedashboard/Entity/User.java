package com.zorvyn.financedashboard.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "users") // using custom table name to avoid conflicts with reserved keywords
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;

    // indicates whether user is ACTIVE or INACTIVE
    private String status;

    // many users can have the same role (ADMIN / ANALYST / VIEWER)
    // this creates a foreign key relation with role table
    @ManyToOne
    @JoinColumn(name="role_id")
    private Role role;
}