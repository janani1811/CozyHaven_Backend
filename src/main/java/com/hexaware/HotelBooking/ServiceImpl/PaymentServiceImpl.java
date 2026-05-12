package com.hexaware.HotelBooking.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.HotelBooking.Dto.PaymentDTO;
import com.hexaware.HotelBooking.Entity.Booking;
import com.hexaware.HotelBooking.Entity.Payment;
import com.hexaware.HotelBooking.Enum.PaymentStatus;
import com.hexaware.HotelBooking.Repository.BookingRepository;
import com.hexaware.HotelBooking.Repository.PaymentRepository;
import com.hexaware.HotelBooking.Service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired 
    private PaymentRepository repo;

    @Autowired 
    private BookingRepository bookingRepo;

    public Payment processPayment(PaymentDTO dto) {

        Booking booking = bookingRepo.findById(dto.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Payment p = new Payment();
        p.setBooking(booking);
        p.setAmount(dto.getAmount());
        p.setMethod(dto.getMethod());
        p.setStatus(PaymentStatus.SUCCESS);

        return repo.save(p);
    }
}