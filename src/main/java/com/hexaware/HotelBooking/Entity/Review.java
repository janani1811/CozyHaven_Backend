package com.hexaware.HotelBooking.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reviewId;

    private int rating;
    private String comment;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"reviews", "bookings"})
    private User user;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    @JsonIgnoreProperties({"reviews", "rooms"})
    private Hotel hotel;
}