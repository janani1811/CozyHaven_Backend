package com.hexaware.HotelBooking.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hexaware.HotelBooking.Entity.User;
import com.hexaware.HotelBooking.Response.ApiResponse;
import com.hexaware.HotelBooking.Service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;
    
    
    @PostMapping("/add")
    public ResponseEntity<ApiResponse<User>> addUser(@RequestBody User user) {
        return ResponseEntity.ok(
            new ApiResponse<>(true, "User added", 200, service.save(user))
        );
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<User>>> getAll() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Users fetched", 200, service.getAll()));
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<ApiResponse<User>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(true, "User found", 200, service.getById(id)));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<User>> update(@PathVariable Long id, @RequestBody User user) {
        return ResponseEntity.ok(new ApiResponse<>(true, "User updated", 200, service.update(id, user)));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "User deleted", 200, null));
    }
}