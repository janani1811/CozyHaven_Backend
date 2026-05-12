package com.hexaware.HotelBooking.Service;
import java.util.List;
import com.hexaware.HotelBooking.Dto.HotelDTO;
import com.hexaware.HotelBooking.Entity.Hotel;

public interface HotelService {
    Hotel save(Hotel hotel);

    List<Hotel> getAll();

    Hotel getById(Long id);

    void delete(Long id);
    
    Hotel update(Long id, Hotel hotel);
}