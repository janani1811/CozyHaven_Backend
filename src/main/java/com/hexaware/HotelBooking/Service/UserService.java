package com.hexaware.HotelBooking.Service;
import java.util.*;
import com.hexaware.HotelBooking.Entity.User;

public interface UserService {

	User save(User user);
	
    List<User> getAll();

    User getById(Long id);

    void delete(Long id);

    User update(Long id, User user); 
}