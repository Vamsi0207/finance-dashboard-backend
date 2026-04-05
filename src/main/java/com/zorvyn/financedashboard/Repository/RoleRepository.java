package com.zorvyn.financedashboard.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zorvyn.financedashboard.Entity.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role,Long> {
    
}
