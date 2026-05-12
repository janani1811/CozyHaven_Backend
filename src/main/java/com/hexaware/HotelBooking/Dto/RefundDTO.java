package com.hexaware.HotelBooking.Dto;


import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RefundDTO {

    private Long refundId;

    @NotNull(message = "Booking ID required")
    private Long bookingId;

    @NotNull(message = "Amount required")
    @Positive(message = "Refund must be positive")
    private Double amount;
}
