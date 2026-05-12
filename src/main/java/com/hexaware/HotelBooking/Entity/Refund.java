package com.hexaware.HotelBooking.Entity;

import com.hexaware.HotelBooking.Enum.RefundStatus;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Refund {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long refundId;

    private Double amount;

    @Enumerated(EnumType.STRING)
    private RefundStatus status;

    @OneToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;
}