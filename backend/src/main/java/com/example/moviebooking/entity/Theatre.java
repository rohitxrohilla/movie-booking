package com.example.moviebooking.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
@Entity @Table(name="theatres") public class Theatre {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @NotBlank private String name; @NotBlank private String location; @Min(1) private int totalSeats;
 public Long getId(){return id;} public void setId(Long v){id=v;} public String getName(){return name;} public void setName(String v){name=v;} public String getLocation(){return location;} public void setLocation(String v){location=v;} public int getTotalSeats(){return totalSeats;} public void setTotalSeats(int v){totalSeats=v;}
}
