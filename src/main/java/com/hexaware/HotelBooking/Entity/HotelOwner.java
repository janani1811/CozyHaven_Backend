package com.hexaware.HotelBooking.Entity;

import jakarta.persistence.*;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HotelOwner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ownerId;

    private String businessName;
    private String gstNumber;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}