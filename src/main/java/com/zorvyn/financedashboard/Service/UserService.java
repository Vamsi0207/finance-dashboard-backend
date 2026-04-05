package com.zorvyn.financedashboard.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.zorvyn.financedashboard.Entity.User;
import com.zorvyn.financedashboard.Repository.UserRepository;

@Service
public class UserService {
    
    private final UserRepository repo;

    // constructor injection for better clarity and easier testing
    public UserService(UserRepository repo){
        this.repo = repo;
    }

    // create a new user with basic validation
    public User create(User user){

        // ensure email is provided (minimal validation for now)
        if(user.getEmail() == null || user.getEmail().isEmpty()){
            throw new RuntimeException("Email is required");
        }

        return repo.save(user);
    }

    // fetch user by id, throws error if user does not exist
    public User getById(Long id){
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // delete user by id
    public void delete(Long id){
        repo.deleteById(id);
    }

    // fetch all users
    public List<User> getAll(){
        return repo.findAll();
    }
}