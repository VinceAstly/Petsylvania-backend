package com.appdevg5.petel.petsylvania.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.appdevg5.petel.petsylvania.entity.RoomEntity;

@Repository
public interface RoomRepository extends JpaRepository<RoomEntity, Integer> {
    RoomEntity findByRoomId(int roomId);
}
