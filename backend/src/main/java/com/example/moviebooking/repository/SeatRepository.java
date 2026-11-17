package com.example.moviebooking.repository; import com.example.moviebooking.entity.Seat; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface SeatRepository extends JpaRepository<Seat,Long>{List<Seat> findByTheatreIdOrderBySeatNumber(Long theatreId); Optional<Seat> findByIdAndTheatreId(Long id,Long theatreId);}
