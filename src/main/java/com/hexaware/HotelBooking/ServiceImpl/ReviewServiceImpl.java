package com.hexaware.HotelBooking.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.HotelBooking.Dto.ReviewDTO;
import com.hexaware.HotelBooking.Entity.Hotel;
import com.hexaware.HotelBooking.Entity.Review;
import com.hexaware.HotelBooking.Entity.User;
import com.hexaware.HotelBooking.Exception.ReviewNotFoundException;
import com.hexaware.HotelBooking.Repository.HotelRepository;
import com.hexaware.HotelBooking.Repository.ReviewRepository;
import com.hexaware.HotelBooking.Repository.UserRepository;
import com.hexaware.HotelBooking.Service.ReviewService;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository repo;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public Review save(Review review) {

        if (review.getUser() == null || review.getHotel() == null) {
            throw new RuntimeException("User or Hotel is missing in request");
        }

        User user = userRepository.findById(review.getUser().getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Hotel hotel = hotelRepository.findById(review.getHotel().getHotelId())
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        review.setUser(user);
        review.setHotel(hotel);

        return repo.save(review);
    }

    @Override
    public List<Review> getAll() {
        return repo.findAll();
    }

    @Override
    public Review getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ReviewNotFoundException("Review not found with id " + id));
    }

    @Override
    public void delete(Long id) {
        Review review = repo.findById(id)
                .orElseThrow(() -> new ReviewNotFoundException("Review not found with id " + id));

        repo.delete(review);
    }
}