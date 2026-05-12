package com.hexaware.HotelBooking.Dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ReviewDTO {

    private Long reviewId;

    @NotNull(message = "User ID required")
    private Long userId;

    @NotNull(message = "Hotel ID required")
    private Long hotelId;

    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 5, message = "Rating cannot exceed 5")
    private int rating;

    @NotBlank(message = "Comment required")
    private String comment;
}