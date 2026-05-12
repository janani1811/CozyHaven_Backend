package com.hexaware.HotelBooking.Dto;


import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class HotelDTO {

    private Long hotelId;

    @NotBlank(message = "Hotel name required")
    private String name;

    @NotBlank(message = "City required")
    private String city;

    @Size(max = 500, message = "Description too long")
    private String description;

    private String amenities;
}