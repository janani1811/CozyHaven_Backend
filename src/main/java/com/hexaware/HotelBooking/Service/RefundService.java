package com.hexaware.HotelBooking.Service;

import com.hexaware.HotelBooking.Dto.RefundDTO;
import com.hexaware.HotelBooking.Entity.Refund;

public interface RefundService {
    Refund processRefund(RefundDTO dto);
}