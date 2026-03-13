package com.hotel_system.hotel.controller;

import com.hotel_system.hotel.entity.Hotel;
import com.hotel_system.hotel.service.HotelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/property-view")
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    // 1
    @GetMapping("/all-hotels")
    public ResponseEntity<List<Hotel>> getAllHotels(){
        List<Hotel> hotels = hotelService.getAllHotels();
        return ResponseEntity.ok(hotels);
    }

    // 2
    @GetMapping("/certain-hotel/{id}")
    public ResponseEntity<Hotel> getCertainHotelById(@PathVariable Long id){
        Hotel hotel = hotelService.getCertainHotelById(id);
        return ResponseEntity.ok(hotel);
    }

    // 3
    @GetMapping("/search")
    public List<Hotel> searchHotels(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String amenity
    ) {

        return hotelService.getHotelsByCertainParameter(name, brand, city, country, amenity);
    }

    // 4
    @PostMapping("/new-hotel")
    public ResponseEntity<Hotel> createNewHotel(@RequestBody Hotel hotel){
        Hotel savedHotel = hotelService.createNewHotel(hotel);
        return ResponseEntity.ok(savedHotel);
    }

    // 5
    @PostMapping("/add-amenities-to-the-hotel/{id}")
    public ResponseEntity<Hotel> addAmenities(@PathVariable Long id, @RequestBody List<String> amenities){
        Hotel updatedHotel = hotelService.addAmenitiesToTheHotel(id, amenities);
        return ResponseEntity.ok(updatedHotel);
    }

    // 6
    @GetMapping("/histogram/{param}")
    public ResponseEntity<Map<String, Long>> getHistogram(@PathVariable String param) {
        Map<String, Long> histogram = hotelService.getHistogram(param);
        return ResponseEntity.ok(histogram);
    }





}
