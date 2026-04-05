package com.zorvyn.financedashboard.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zorvyn.financedashboard.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    
}
