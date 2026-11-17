package com.example.moviebooking.entity;
import jakarta.persistence.*;
@Entity @Table(name="booking_seats",uniqueConstraints=@UniqueConstraint(name="uk_booking_seat",columnNames={"booking_id","seat_id"}),indexes=@Index(name="idx_booking_seat_booking",columnList="booking_id")) public class BookingSeat {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="booking_id",nullable=false) private Booking booking; @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="show_id",nullable=false) private MovieShow show; @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="seat_id",nullable=false) private Seat seat;
 public Long getId(){return id;} public void setId(Long v){id=v;} public Booking getBooking(){return booking;} public void setBooking(Booking v){booking=v;} public MovieShow getShow(){return show;} public void setShow(MovieShow v){show=v;} public Seat getSeat(){return seat;} public void setSeat(Seat v){seat=v;}
}
