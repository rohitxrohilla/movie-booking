package com.example.moviebooking.entity;
import jakarta.persistence.*;
@Entity @Table(name="seats",uniqueConstraints=@UniqueConstraint(name="uk_theatre_seat",columnNames={"theatre_id","seat_number"})) public class Seat {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="theatre_id",nullable=false) private Theatre theatre; @Column(name="seat_number",nullable=false) private String seatNumber;
 public Long getId(){return id;} public void setId(Long v){id=v;} public Theatre getTheatre(){return theatre;} public void setTheatre(Theatre v){theatre=v;} public String getSeatNumber(){return seatNumber;} public void setSeatNumber(String v){seatNumber=v;}
}
