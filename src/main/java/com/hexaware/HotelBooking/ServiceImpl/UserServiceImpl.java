package com.hexaware.HotelBooking.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.HotelBooking.Entity.User;
import com.hexaware.HotelBooking.Exception.UserNotFoundException;
import com.hexaware.HotelBooking.Repository.UserRepository;
import com.hexaware.HotelBooking.Service.UserService;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;


    @Override
    public User save(User user) {
        return repo.save(user);
    }
    
    @Override
    public List<User> getAll() {
        return repo.findAll();
    }

 
    public User getById(Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found"));
    }
  
    @Override
    public void delete(Long id) {
        User user = repo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + id));

        repo.delete(user);
    }

    
    @Override
    public User update(Long id, User updatedUser) {

        User existing = repo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + id));

        existing.setFullName(updatedUser.getFullName());
        existing.setEmail(updatedUser.getEmail());
        existing.setPhone(updatedUser.getPhone());

        
        if (updatedUser.getPassword() != null) {
            existing.setPassword(updatedUser.getPassword());
        }

        return repo.save(existing);
    }
}