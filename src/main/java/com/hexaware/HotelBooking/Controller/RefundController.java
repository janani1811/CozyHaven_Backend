package com.hexaware.HotelBooking.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hexaware.HotelBooking.Dto.RefundDTO;
import com.hexaware.HotelBooking.Entity.Refund;
import com.hexaware.HotelBooking.Response.ApiResponse;
import com.hexaware.HotelBooking.Service.RefundService;

@RestController
@RequestMapping("/refund")
public class RefundController {

    @Autowired
    private RefundService service;

    @PostMapping("/process")
    public ResponseEntity<ApiResponse<Refund>> processRefund(@RequestBody RefundDTO dto) {

        Refund refund = service.processRefund(dto);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Refund processed successfully", 200, refund)
        );
    }
}