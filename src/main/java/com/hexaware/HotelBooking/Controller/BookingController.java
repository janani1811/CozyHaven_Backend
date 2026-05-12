package com.hexaware.HotelBooking.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hexaware.HotelBooking.Entity.Booking;
import com.hexaware.HotelBooking.Response.ApiResponse;
import com.hexaware.HotelBooking.Service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService service;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<Booking>> save(@RequestBody Booking booking) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Booking saved", 200, service.save(booking)));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Booking>>> getAll() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Bookings fetched", 200, service.getAll()));
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<ApiResponse<Booking>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Booking found", 200, service.getById(id)));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Booking deleted", 200, null));
    }
}