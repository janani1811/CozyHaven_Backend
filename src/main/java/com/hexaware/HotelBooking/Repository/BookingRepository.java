package com.hexaware.HotelBooking.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.HotelBooking.Entity.Booking;


public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserUserId(Long userId);

    // Important for availability check
    List<Booking> findByRoomRoomIdAndCheckOutDateAfterAndCheckInDateBefore(
            Long roomId,
            LocalDate checkIn,
            LocalDate checkOut
    );
}