package com.hexaware.HotelBooking.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.HotelBooking.Dto.HotelDTO;
import com.hexaware.HotelBooking.Entity.Hotel;
import com.hexaware.HotelBooking.Exception.HotelNotFoundException;
import com.hexaware.HotelBooking.Repository.HotelRepository;
import com.hexaware.HotelBooking.Service.HotelService;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    private HotelRepository repo;

    @Override
    public Hotel save(Hotel hotel) {
        return repo.save(hotel);
    }

    @Override
    public List<Hotel> getAll() {
        return repo.findAll();
    }

    @Override
    public Hotel getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new HotelNotFoundException("Hotel not found with id " + id));
    }

    @Override
    public void delete(Long id) {
        Hotel hotel = repo.findById(id)
                .orElseThrow(() -> new HotelNotFoundException("Hotel not found with id " + id));

        repo.delete(hotel);
    }
    
    @Override
    public Hotel update(Long id, Hotel hotel) {

        Hotel existing = repo.findById(id)
                .orElseThrow(() -> new HotelNotFoundException("Hotel not found with id " + id));

        existing.setName(hotel.getName());
        existing.setCity(hotel.getCity());
        existing.setDescription(hotel.getDescription());
        existing.setAmenities(hotel.getAmenities());

        return repo.save(existing);
    }
}