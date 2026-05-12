package com.hexaware.HotelBooking.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.HotelBooking.Entity.Room;


public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByHotelHotelId(Long hotelId);
}