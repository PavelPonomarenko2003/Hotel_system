package com.hotel_system.hotel.service;

import com.hotel_system.hotel.entity.Amenity;
import com.hotel_system.hotel.entity.Hotel;
import com.hotel_system.hotel.exception.DatabaseException;
import com.hotel_system.hotel.exception.HotelNotFoundException;
import com.hotel_system.hotel.exception.IncorrectDataException;
import com.hotel_system.hotel.repository.HotelRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class HotelService {

    private final HotelRepository hotelRepository;
    private final AmenityService amenityService;

    public HotelService(HotelRepository hotelRepository, AmenityService amenityService) {
        this.hotelRepository = hotelRepository;
        this.amenityService = amenityService;
    }

    // 1
    public List<Hotel> getAllHotels(){
        if(hotelRepository.getAllHotels().isEmpty()) throw new DatabaseException("Check DB connection!");
        List<Hotel> hotels = hotelRepository.findAll();
        return hotelRepository.getAllHotels();
    }

    // 2
    public Hotel getCertainHotelById(Long id){
        return hotelRepository.getHotelById(id).orElseThrow(() -> new HotelNotFoundException("There is no such hotel!"));
    }


    // 3
    public List<Hotel> getHotelsByCertainParameter(String name, String brand, String city, String country, String amenity) {

        if(name != null) return hotelRepository.getHotelsByName(name);

        if(brand != null) return hotelRepository.getHotelsByBrand(brand);

        if(city != null) return hotelRepository.getHotelsByAddress_City(city);

        if(country != null) return hotelRepository.getHotelsByAddress_Country(country);

        if(amenity != null) return hotelRepository.getHotelsByAmenity(amenity);

        // if nothing appropriate
        if (name == null && brand == null && city == null && country == null && amenity == null) {
            throw new IncorrectDataException("At list one parameter has to be chosen!");
        }

        return hotelRepository.getAllHotels();
    }


    // 4
    public Hotel createNewHotel(Hotel hotel){
        return hotelRepository.save(hotel);
    }


    // 5
    public Hotel addAmenitiesToTheHotel(Long hotelId, List<String> amenities){
        Hotel hotel = hotelRepository.getHotelById(hotelId)
                .orElseThrow(() -> new HotelNotFoundException("There is no such hotel!"));
        Set<Amenity> amenitySet = amenities.stream()
                .map(amenityService::getOrCreateAmenity)
                .collect(Collectors.toSet());

        hotel.getAmenities().addAll(amenitySet);

        return hotelRepository.save(hotel);

    }


    // 6
    public Map<String, Long> getHistogram(String param) {
        switch (param.toLowerCase()) {
            case "brand":
                return hotelRepository.countByBrand().stream()
                        .collect(Collectors.toMap(row -> (String) row[0], row -> ((Number) row[1]).longValue()));
            case "city":
                return hotelRepository.countByCity().stream()
                        .collect(Collectors.toMap(row -> (String) row[0], row -> ((Number) row[1]).longValue()));
            case "country":
                return hotelRepository.countByCountry().stream()
                        .collect(Collectors.toMap(row -> (String) row[0], row -> ((Number) row[1]).longValue()));
            case "amenities":
                return hotelRepository.countByAmenity().stream()
                        .collect(Collectors.toMap(row -> (String) row[0], row -> ((Number) row[1]).longValue()));
            default:
                throw new IllegalArgumentException("Unknown parameter: " + param);
        }
    }








}

