package com.hexaware.HotelBooking.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hexaware.HotelBooking.Entity.Room;
import com.hexaware.HotelBooking.Response.ApiResponse;
import com.hexaware.HotelBooking.Service.RoomService;

@RestController
@RequestMapping("/room")
public class RoomController {

    @Autowired
    private RoomService service;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<Room>> save(@RequestBody Room room) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Room saved", 200, service.save(room)));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Room>>> getAll() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Rooms fetched", 200, service.getAll()));
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<ApiResponse<Room>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Room found", 200, service.getById(id)));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Room deleted", 200, null));
    }
    
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Room>> update(@PathVariable Long id, @RequestBody Room room) {
        return ResponseEntity.ok(
            new ApiResponse<>(true, "Room updated", 200, service.update(id, room))
        );
    }
}