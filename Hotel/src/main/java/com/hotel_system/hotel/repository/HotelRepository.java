package com.hotel_system.hotel.repository;

import com.hotel_system.hotel.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {

    // 1
    // @Query("SELECT DISTINCT h FROM Hotel h LEFT JOIN FETCH h.amenities")  (IF we will have troubles with LAZY-FETCH)
    @Query(value = "SELECT * FROM hotels", nativeQuery = true)
    List<Hotel> getAllHotels();


    // 2
    @Query(value = "SELECT * FROM hotels WHERE hotels.id = :id", nativeQuery = true)
    Optional<Hotel> getHotelById(@Param("id") Long id);


    // 3
    List<Hotel> getHotelsByName(String name);

    List<Hotel> getHotelsByBrand(String brand);

    List<Hotel> getHotelsByAddress_City(String city);

    List<Hotel> getHotelsByAddress_Country(String city);

    @Query(value = "SELECT * FROM hotels LEFT JOIN hotel_amenities ON hotels.id = hotel_amenities.hotel_id" +
            " LEFT JOIN amenities ON hotel_amenities.amenity_id = amenities.id WHERE LOWER(a.name) = LOWER(:amenity)", nativeQuery = true)
    List<Hotel> getHotelsByAmenity(String amenity);


    // 4 save() from JPA!

    // 6
    // Grouping by different fields

    @Query(value = "SELECT brand, COUNT(*) FROM hotels GROUP BY brand", nativeQuery = true)
    List<Object[]> countByBrand();

    @Query(value = "SELECT city, COUNT(*) FROM hotels GROUP BY city", nativeQuery = true)
    List<Object[]> countByCity();

    @Query(value = "SELECT country, COUNT(*) FROM hotels GROUP BY country", nativeQuery = true)
    List<Object[]> countByCountry();

    @Query(value = "SELECT amenities.name, COUNT(*) FROM amenities" +
            " LEFT JOIN hotel_amenities ON amenities.id = hotel_amenities.amenity_id GROUP BY amenities.name ",
            nativeQuery = true)
    List<Object[]> countByAmenity();



}
