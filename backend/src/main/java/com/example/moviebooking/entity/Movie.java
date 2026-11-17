package com.example.moviebooking.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
@Entity @Table(name="movies") public class Movie {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Column(nullable=false,length=160) private String title;
 @Column(length=2000) private String description;
 @NotBlank private String genre; @NotBlank private String language;
 @Min(1) private int durationMinutes; @DecimalMin("0.0") @DecimalMax("10.0") private double rating;
 private String posterUrl; private boolean active=true;
 public Long getId(){return id;} public void setId(Long v){id=v;} public String getTitle(){return title;} public void setTitle(String v){title=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public String getGenre(){return genre;} public void setGenre(String v){genre=v;} public String getLanguage(){return language;} public void setLanguage(String v){language=v;} public int getDurationMinutes(){return durationMinutes;} public void setDurationMinutes(int v){durationMinutes=v;} public double getRating(){return rating;} public void setRating(double v){rating=v;} public String getPosterUrl(){return posterUrl;} public void setPosterUrl(String v){posterUrl=v;} public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
