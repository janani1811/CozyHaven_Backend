package com.hexaware.HotelBooking.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.HotelBooking.Dto.RefundDTO;
import com.hexaware.HotelBooking.Entity.Booking;
import com.hexaware.HotelBooking.Entity.Refund;
import com.hexaware.HotelBooking.Enum.RefundStatus;
import com.hexaware.HotelBooking.Repository.BookingRepository;
import com.hexaware.HotelBooking.Repository.RefundRepository;
import com.hexaware.HotelBooking.Service.RefundService;

@Service
public class RefundServiceImpl implements RefundService {

    @Autowired 
    private RefundRepository repo;
    @Autowired 
    private BookingRepository bookingRepo;

    public Refund processRefund(RefundDTO dto) {

    	Booking booking = bookingRepo.findById(dto.getBookingId())
    	        .orElseThrow(() -> new RuntimeException("Booking not found"));
    	
        Refund r = new Refund();
        r.setBooking(booking);
        r.setAmount(dto.getAmount());
        r.setStatus(RefundStatus.COMPLETED);

        return repo.save(r);
    }
}
