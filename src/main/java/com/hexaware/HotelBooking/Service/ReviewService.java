package com.hexaware.HotelBooking.Service;

import java.util.List;

import com.hexaware.HotelBooking.Entity.Review;

public interface ReviewService {

    Review save(Review review);

    List<Review> getAll();

    Review getById(Long id);

    void delete(Long id);
}