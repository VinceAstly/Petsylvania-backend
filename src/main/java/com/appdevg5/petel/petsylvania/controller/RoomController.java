package com.appdevg5.petel.petsylvania.controller;

import com.appdevg5.petel.petsylvania.entity.RoomEntity;
import com.appdevg5.petel.petsylvania.service.RoomService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/room")
@CrossOrigin(origins = "https://localhost:3000")
public class RoomController {

    @Autowired
    private RoomService rserv;

    @GetMapping("/print")
    public String print() {
        return "Hello, Room";
    }

    //Create of CRUD
    @PostMapping("/postroomrecord")
    public RoomEntity postRoomRecord(@RequestBody RoomEntity room) {
        return rserv.postRoomRecord(room);
    }

    //Read all of CRUD
    @GetMapping("/getAllRoom")
    public List<RoomEntity> getAllRoom() {
        return rserv.getAllRooms();
    }

    //Read by ID
    @GetMapping("/{id}")
    public RoomEntity getRoomById(@PathVariable Integer id) {
        return rserv.getRoomById(id);
    }

    //Update of CRUD
    @PutMapping("/{id}")
    public RoomEntity updateRoom(@PathVariable Integer id, @RequestBody RoomEntity room) {
        return rserv.updateRoom(id, room);
    }

    //Delete of CRUD
    @DeleteMapping("/{id}")
    public String deleteRoom(@PathVariable Integer id) {
        rserv.deleteRoom(id);
        return "Room with id " + id + " deleted successfully.";
    }
}
