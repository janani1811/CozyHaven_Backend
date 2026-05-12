package com.hexaware.HotelBooking.Dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RoomDTO {

    private Long roomId;

    @NotBlank(message = "Bed type required")
    private String bedType;

    @NotNull(message = "Base fare required")
    @Positive(message = "Base fare must be positive")
    private Double baseFare;

    @NotNull(message = "Max people required")
    @Min(value = 1, message = "Minimum 1 person required")
    private Integer maxPeople;

    private Boolean ac;

    private String roomSize;

    @NotNull(message = "Hotel ID required")
    private Long hotelId;
}