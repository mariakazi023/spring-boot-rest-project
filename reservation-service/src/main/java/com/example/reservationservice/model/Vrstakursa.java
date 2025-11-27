package com.example.reservationservice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "vrstakursa")
public class Vrstakursa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idVrstaKursa", nullable = false)
    private Integer idVrstaKursa;

    @Column(name = "naziv", length = 45)
    private String naziv;

    @Column(name = "nazivSlike", length = 45)
    private String nazivSlike;

}