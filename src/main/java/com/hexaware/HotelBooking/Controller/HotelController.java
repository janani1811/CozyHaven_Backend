package com.hexaware.HotelBooking.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hexaware.HotelBooking.Entity.Hotel;
import com.hexaware.HotelBooking.Response.ApiResponse;
import com.hexaware.HotelBooking.Service.HotelService;

@RestController
@RequestMapping("/hotel")
public class HotelController {

    @Autowired
    private HotelService service;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<Hotel>> save(@RequestBody Hotel hotel) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Hotel saved", 200, service.save(hotel)));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Hotel>>> getAll() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Hotels fetched", 200, service.getAll()));
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<ApiResponse<Hotel>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Hotel found", 200, service.getById(id)));
    }
    
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Hotel>> updateHotel(
            @PathVariable Long id,
            @RequestBody Hotel hotel) {

        Hotel updated = service.update(id, hotel);

        return ResponseEntity.ok(
            new ApiResponse<>(true, "Hotel updated", 200, updated)
        );
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Hotel deleted", 200, null));
    }
}