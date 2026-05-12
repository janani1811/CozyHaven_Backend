package com.hexaware.HotelBooking.Service;

import com.hexaware.HotelBooking.Dto.LoginRequest;
import com.hexaware.HotelBooking.Dto.UserDTO;
import com.hexaware.HotelBooking.Entity.User;

public interface AuthService {
    String login(LoginRequest request);
    User register(UserDTO dto);
}