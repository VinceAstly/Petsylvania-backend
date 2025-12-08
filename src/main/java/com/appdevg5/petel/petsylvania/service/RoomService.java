package com.appdevg5.petel.petsylvania.service;

import com.appdevg5.petel.petsylvania.entity.RoomEntity;
import com.appdevg5.petel.petsylvania.repository.RoomRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    @Autowired
    private RoomRepository rrepo;

    public RoomService() {
        super();
    }

    //Create of CRUD
    public RoomEntity postRoomRecord(RoomEntity room) {
        return rrepo.save(room);
    }

    //Read all of CRUD
    public List<RoomEntity> getAllRooms() {
        return rrepo.findAll();
    }

    //Read by ID
    public RoomEntity getRoomById(int id) {
        return rrepo.findById(id).orElse(null);
    }

    //Update of CRUD
    public RoomEntity updateRoom(int id, RoomEntity roomDetails) {
        RoomEntity room = rrepo.findById(id).orElseThrow(() ->
                new RuntimeException("Room not found with id: " + id));

        room.setRoomType(roomDetails.getRoomType());
        room.setCapacity(roomDetails.getCapacity());
        room.setPricePerNight(roomDetails.getPricePerNight());
        room.setAvailabilityStatus(roomDetails.getAvailabilityStatus());

        return rrepo.save(room);
    }

    //Delete of CRUD
    public void deleteRoom(int id) {
        rrepo.deleteById(id);
    }
}
