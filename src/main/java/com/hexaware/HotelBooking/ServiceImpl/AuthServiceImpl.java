package com.hexaware.HotelBooking.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.HotelBooking.Dto.LoginRequest;
import com.hexaware.HotelBooking.Dto.UserDTO;
import com.hexaware.HotelBooking.Entity.User;
import com.hexaware.HotelBooking.Enum.Roles;
import com.hexaware.HotelBooking.Repository.UserRepository;
import com.hexaware.HotelBooking.Security.JWTUtil;
import com.hexaware.HotelBooking.Service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired 
    private UserRepository userRepo;
    @Autowired 
    private JWTUtil jwtUtil;

    @Override
    public String login(LoginRequest request) {

        User user = userRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        
        System.out.println("LOGIN SERVICE CALLED");
        System.out.println("EMAIL: " + request.getEmail());
        System.out.println("PASSWORD: " + request.getPassword());
        
        return jwtUtil.generateToken(user.getEmail());
    }

    @Override
    public User register(UserDTO dto) {

        User user = new User();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setPhone(dto.getPhone());
        user.setRole(Roles.USER);

        return userRepo.save(user);
    }

}