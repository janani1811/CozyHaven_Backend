package com.hexaware.HotelBooking.Service;

import com.hexaware.HotelBooking.Dto.BookingDTO;
import com.hexaware.HotelBooking.Entity.Booking;

import java.util.*;

public interface BookingService {
	Booking save(Booking booking);
    List<Booking> getAll();
    Booking getById(Long id);
    void delete(Long id);
}