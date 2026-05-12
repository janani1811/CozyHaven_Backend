package com.hexaware.HotelBooking.Dto;


import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BookingDTO {

    private Long bookingId;

    @NotNull(message = "User ID required")
    private Long userId;

    @NotNull(message = "Room ID required")
    private Long roomId;

    @NotNull(message = "Check-in date required")
    @FutureOrPresent(message = "Check-in must be today or future")
    private LocalDate checkInDate;

    @NotNull(message = "Check-out date required")
    @Future(message = "Check-out must be future")
    private LocalDate checkOutDate;

    @Min(value = 1, message = "At least 1 adult required")
    private int adults;

    @Min(value = 0, message = "Children cannot be negative")
    private int children;
}
