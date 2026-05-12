package com.hexaware.HotelBooking.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.HotelBooking.Dto.BookingDTO;
import com.hexaware.HotelBooking.Entity.Booking;
import com.hexaware.HotelBooking.Entity.Room;
import com.hexaware.HotelBooking.Entity.User;
import com.hexaware.HotelBooking.Enum.BookingStatus;
import com.hexaware.HotelBooking.Exception.BookingNotFoundException;
import com.hexaware.HotelBooking.Repository.BookingRepository;
import com.hexaware.HotelBooking.Repository.RoomRepository;
import com.hexaware.HotelBooking.Repository.UserRepository;
import com.hexaware.HotelBooking.Service.BookingService;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository repo;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Override
    public Booking save(Booking booking) {

        Long userId = booking.getUser().getUserId();
        Long roomId = booking.getRoom().getRoomId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        booking.setUser(user);
        booking.setRoom(room);

        return repo.save(booking);
    }
    
    @Override
    public List<Booking> getAll() {
        List<Booking> bookings = repo.findAll();

        bookings.forEach(b -> {
            b.getUser().getFullName(); // force initialization
            b.getRoom().getBedType();
        });

        return bookings;
    }
    
    @Override
    public Booking getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found with id " + id));
    }

    @Override
    public void delete(Long id) {
        Booking booking = repo.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found with id " + id));

        repo.delete(booking);
    }
}