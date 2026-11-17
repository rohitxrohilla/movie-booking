package com.example.moviebooking.dto;
import java.math.BigDecimal; import java.time.LocalDateTime; import java.util.List;
public final class ApiDtos { private ApiDtos(){}
 public record MovieView(Long id,String title,String description,String genre,String language,int durationMinutes,double rating,String posterUrl,boolean active){}
 public record TheatreView(Long id,String name,String location,int totalSeats){}
 public record ShowView(Long id,Long movieId,String movieTitle,Long theatreId,String theatreName,String location,LocalDateTime startTime,BigDecimal ticketPrice){}
 public record SeatView(Long id,String seatNumber,boolean available){}
 public record BookingView(String bookingReference,String customerName,String customerEmail,Long showId,String movieTitle,String theatreName,LocalDateTime showTime,List<String> seats,BigDecimal totalAmount,String status,LocalDateTime createdAt){}
}
