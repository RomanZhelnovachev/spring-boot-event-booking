package com.skillbox.booking_app.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LocationDto(
        @NotNull Long id,
        @NotBlank String address) {
}
