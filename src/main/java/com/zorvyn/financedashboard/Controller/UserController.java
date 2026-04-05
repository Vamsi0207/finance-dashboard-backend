package com.zorvyn.financedashboard.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.zorvyn.financedashboard.Entity.User;
import com.zorvyn.financedashboard.Service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
    
    private final UserService service;

    // constructor injection to keep dependencies explicit and easier to test
    public UserController(UserService service){
        this.service = service;
    }

    // create a new user
    // restricted to ADMIN since user management should not be open to others
    @PostMapping
    public User create(@RequestBody User user, @RequestHeader String role) {

        if (!role.equals("ADMIN")) {
            throw new RuntimeException("Only ADMIN can create users");
        }

        return service.create(user);
    }

    // fetch all users
    // again restricted to ADMIN to avoid exposing user data
    @GetMapping
    public List<User> getAll(@RequestHeader String role) {

        if (!role.equals("ADMIN")) {
            throw new RuntimeException("Access denied");
        }

        return service.getAll();
    }

    // fetch a specific user by id
    // no restriction here
    @GetMapping("/{id}")
    public User getById(@PathVariable Long id){
        return service.getById(id);
    }

    // delete a user
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "User deleted successfully";
    }
}