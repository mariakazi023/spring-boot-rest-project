package com.example.reservationservice.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "registrovankorisnik")
public class Registrovankorisnik {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRegistrovanKorisnik", nullable = false)
    private Integer idRegistrovanKorisnik;

    @Column(name = "username", length = 100)
    private String username;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "rodjendan")
    private LocalDate rodjendan;

    @Column(name = "sifra", length = 45)
    private String sifra;

    @Column(name = "nazivSlike", length = 45)
    private String nazivSlike;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "uloga_iduloga", nullable = false)
    @JsonIgnore
    private Uloga uloga_iduloga;

}