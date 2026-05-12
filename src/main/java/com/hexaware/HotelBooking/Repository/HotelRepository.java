package com.hexaware.HotelBooking.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.HotelBooking.Entity.Hotel;


public interface HotelRepository extends JpaRepository<Hotel, Long> {

    List<Hotel> findByCity(String city);
}