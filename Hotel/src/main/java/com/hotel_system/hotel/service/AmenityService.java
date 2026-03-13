package com.hotel_system.hotel.service;

import com.hotel_system.hotel.entity.Amenity;
import com.hotel_system.hotel.repository.AmenityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(rollbackFor = Exception.class)
public class AmenityService {

    private final AmenityRepository amenityRepository;

    public AmenityService(AmenityRepository amenityRepository) {
        this.amenityRepository = amenityRepository;
    }

    public Amenity getOrCreateAmenity(String name) {
        return amenityRepository.getAmenityByName(name)
                .orElseGet(() -> amenityRepository.save(new Amenity(name)));
    }

}
