package com.hexaware.HotelBooking.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hexaware.HotelBooking.Dto.PaymentDTO;
import com.hexaware.HotelBooking.Entity.Payment;
import com.hexaware.HotelBooking.Response.ApiResponse;
import com.hexaware.HotelBooking.Service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService service;

    @PostMapping("/pay")
    public ResponseEntity<ApiResponse<Payment>> processPayment(@RequestBody PaymentDTO dto) {

        Payment payment = service.processPayment(dto);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Payment successful", 200, payment)
        );
    }
}