package com.example.moviebooking.dto; import jakarta.validation.constraints.*;
public record MovieRequest(@NotBlank String title,String description,@NotBlank String genre,@NotBlank String language,@Min(1) int durationMinutes,@DecimalMin("0.0") @DecimalMax("10.0") double rating,String posterUrl,Boolean active){}
