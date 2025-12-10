package com.appdevg5.petel.petsylvania.service;

import com.appdevg5.petel.petsylvania.dto.PriceSummary;
import com.appdevg5.petel.petsylvania.entity.RoomEntity;
import com.appdevg5.petel.petsylvania.entity.ServiceEntity;
import com.appdevg5.petel.petsylvania.repository.RoomRepository;
import com.appdevg5.petel.petsylvania.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class PriceCalculationService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    public PriceSummary calculatePrice(Integer roomId, List<Integer> serviceIds, LocalDate checkInDate, LocalDate checkOutDate) {
        float roomPriceTotal = 0.0f;
        float servicesPriceTotal = 0.0f;
        long days = 0;

        // 1. Calculate Duration
        if (checkInDate != null && checkOutDate != null) {
            // Include both check-in and check-out days, minimum 1 day
            days = Math.max(1, ChronoUnit.DAYS.between(checkInDate, checkOutDate));
        }
        int totalDays = (int) days;

        // 2. Calculate Room Price
        if (roomId != null) {
            RoomEntity room = roomRepository.findById(roomId).orElse(null);
            if (room != null) {
                roomPriceTotal = room.getPricePerNight() * totalDays;
            }
        }

        // 3. Calculate Services Price
        if (serviceIds != null && !serviceIds.isEmpty()) {
            List<ServiceEntity> services = serviceRepository.findAllById(serviceIds);
            servicesPriceTotal = (float) services.stream().mapToDouble(ServiceEntity::getPrice).sum();
        }

        float totalPrice = roomPriceTotal + servicesPriceTotal;

        return new PriceSummary(roomPriceTotal, servicesPriceTotal, totalDays, totalPrice);
    }
}