package com.hexaware.HotelBooking.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hexaware.HotelBooking.Entity.Review;
import com.hexaware.HotelBooking.Response.ApiResponse;
import com.hexaware.HotelBooking.Service.ReviewService;

@RestController
@RequestMapping("/review")
public class ReviewController {

    @Autowired
    private ReviewService service;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<Review>> save(@RequestBody Review review) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Review saved", 200, service.save(review)));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Review>>> getAll() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Reviews fetched", 200, service.getAll()));
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<ApiResponse<Review>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Review found", 200, service.getById(id)));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Review deleted", 200, null));
    }
}