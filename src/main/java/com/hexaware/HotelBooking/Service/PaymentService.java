package com.hexaware.HotelBooking.Service;

import com.hexaware.HotelBooking.Dto.PaymentDTO;
import com.hexaware.HotelBooking.Entity.Payment;

public interface PaymentService {
    Payment processPayment(PaymentDTO dto);
}