package com.hotel_system.hotel.repository;

import com.hotel_system.hotel.entity.Amenity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AmenityRepository extends JpaRepository<Amenity, Long> {

    @Query(value = "SELECT * FROM amenities WHERE amenities.name = :name", nativeQuery = true)
    Optional<Amenity> getAmenityByName(@Param("name") String name);

}
