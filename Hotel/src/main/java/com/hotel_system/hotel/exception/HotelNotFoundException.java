package com.hotel_system.hotel.exception;

public class HotelNotFoundException extends RuntimeException{

    public HotelNotFoundException(String message) {
        super(message);
    }

}
