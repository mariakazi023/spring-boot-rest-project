package com.example.reservationservice.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "kurs")
public class Kur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idKurs", nullable = false)
    private Integer idKurs;

    @Column(name = "datumPocetka")
    private LocalDate datumPocetka;

    @Column(name = "datumKraja")
    private LocalDate datumKraja;

    @Column(name = "nazivSlike", length = 45)
    private String nazivSlike;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vrstakursa_idVrstaKursa", nullable = false)
    @JsonIgnore
    private Vrstakursa vrstakursa_idVrstaKursa;

}