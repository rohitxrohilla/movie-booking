package com.example.moviebooking.dto; import jakarta.validation.constraints.*; public record TheatreRequest(@NotBlank String name,@NotBlank String location,@Min(1) int totalSeats){}
