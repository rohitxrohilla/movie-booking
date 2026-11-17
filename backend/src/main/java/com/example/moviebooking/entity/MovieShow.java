package com.example.moviebooking.entity;
import jakarta.persistence.*; import java.time.LocalDateTime; import java.math.BigDecimal;
@Entity @Table(name="shows", indexes=@Index(name="idx_show_movie_time",columnList="movie_id, start_time")) public class MovieShow {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="movie_id",nullable=false) private Movie movie;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="theatre_id",nullable=false) private Theatre theatre;
 @Column(name="start_time",nullable=false) private LocalDateTime startTime;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal ticketPrice;
 public Long getId(){return id;} public void setId(Long v){id=v;} public Movie getMovie(){return movie;} public void setMovie(Movie v){movie=v;} public Theatre getTheatre(){return theatre;} public void setTheatre(Theatre v){theatre=v;} public LocalDateTime getStartTime(){return startTime;} public void setStartTime(LocalDateTime v){startTime=v;} public BigDecimal getTicketPrice(){return ticketPrice;} public void setTicketPrice(BigDecimal v){ticketPrice=v;}
}
