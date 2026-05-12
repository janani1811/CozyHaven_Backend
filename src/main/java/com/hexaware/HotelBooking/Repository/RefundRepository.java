package com.hexaware.HotelBooking.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.HotelBooking.Entity.Refund;


public interface RefundRepository extends JpaRepository<Refund, Long> {

    Optional<Refund> findByBookingBookingId(Long bookingId);
}