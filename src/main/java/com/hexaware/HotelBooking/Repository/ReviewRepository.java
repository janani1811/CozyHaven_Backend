package com.hexaware.HotelBooking.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.HotelBooking.Entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByHotelHotelId(Long hotelId);
}