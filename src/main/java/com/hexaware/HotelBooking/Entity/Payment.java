package com.hexaware.HotelBooking.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.hexaware.HotelBooking.Enum.PaymentStatus;

import jakarta.persistence.*;

import lombok.*;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    private Double amount;
    private String method; // Card, UPI, etc.

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @OneToOne
    @JoinColumn(name = "booking_id")
    @JsonIgnoreProperties({"user", "room"})
    private Booking booking;
}