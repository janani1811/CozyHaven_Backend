package com.hexaware.HotelBooking.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.HotelBooking.Dto.RoomDTO;
import com.hexaware.HotelBooking.Entity.Hotel;
import com.hexaware.HotelBooking.Entity.Room;
import com.hexaware.HotelBooking.Exception.RoomNotFoundException;
import com.hexaware.HotelBooking.Repository.HotelRepository;
import com.hexaware.HotelBooking.Repository.RoomRepository;
import com.hexaware.HotelBooking.Service.RoomService;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepository repo;

    @Override
    public Room save(Room room) {
        return repo.save(room);
    }

    @Override
    public List<Room> getAll() {
        return repo.findAll();
    }

    @Override
    public Room getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RoomNotFoundException("Room not found with id " + id));
    }

    @Override
    public void delete(Long id) {
        Room room = repo.findById(id)
                .orElseThrow(() -> new RoomNotFoundException("Room not found with id " + id));

        repo.delete(room);
    }

    @Override
    public Room update(Long id, Room room) {

        Room existing = repo.findById(id)
                .orElseThrow(() -> new RoomNotFoundException("Room not found with id " + id));

        existing.setBedType(room.getBedType());
        existing.setBaseFare(room.getBaseFare());
        existing.setMaxPeople(room.getMaxPeople());
        existing.setAc(room.getAc());
        existing.setRoomSize(room.getRoomSize());

        return repo.save(existing);
    }
}