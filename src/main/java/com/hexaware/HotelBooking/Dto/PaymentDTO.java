package com.hexaware.HotelBooking.Dto;


import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PaymentDTO {

    private Long paymentId;

    @NotNull(message = "Booking ID required")
    private Long bookingId;

    @NotNull(message = "Amount required")
    @Positive(message = "Amount must be positive")
    private Double amount;

    @NotBlank(message = "Payment method required")
    private String method;
}