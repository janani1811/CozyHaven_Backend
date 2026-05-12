package com.hexaware.HotelBooking.Service;

import java.util.List;
import com.hexaware.HotelBooking.Dto.RoomDTO;
import com.hexaware.HotelBooking.Entity.Room;

public interface RoomService {
	Room save(Room room);

    List<Room> getAll();

    Room getById(Long id);

    void delete(Long id);
    
    Room update(Long id, Room room);
}