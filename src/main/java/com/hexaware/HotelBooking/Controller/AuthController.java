package com.hexaware.HotelBooking.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hexaware.HotelBooking.Dto.LoginRequest;
import com.hexaware.HotelBooking.Dto.UserDTO;
import com.hexaware.HotelBooking.Response.ApiResponse;
import com.hexaware.HotelBooking.Service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginRequest request) {

        System.out.println("LOGIN API CALLED");
        System.out.println("EMAIL: " + request.getEmail());
        System.out.println("PASSWORD: " + request.getPassword());

        return ResponseEntity.ok(
            new ApiResponse<>(true, "Login successful", 200, service.login(request))
        );
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Object>> register(@RequestBody UserDTO dto) {
        return ResponseEntity.ok(new ApiResponse<>(true, "User registered", 200, service.register(dto)));
    }
}