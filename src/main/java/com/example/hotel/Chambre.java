package com.example.hotel;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity public class Chambre {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String type;
 public BigDecimal prix;
 public boolean disponible;
}

