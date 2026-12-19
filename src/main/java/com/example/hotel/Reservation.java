package com.example.hotel;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity public class Reservation {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne public Client client;
 @ManyToOne public Chambre chambre;
 public LocalDate dateDebut,dateFin;
 @Column(length=100000) public String preferences;
}

