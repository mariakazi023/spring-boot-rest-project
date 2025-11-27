package com.example.komentarservice.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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

    @Size(max = 100)
    @Column(name = "username", length = 100)
    private String username;

    @Size(max = 100)
    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "rodjendan")
    private LocalDate rodjendan;

    @Size(max = 45)
    @Column(name = "sifra", length = 45)
    private String sifra;

    @Size(max = 45)
    @Column(name = "nazivSlike", length = 45)
    private String nazivSlike;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "uloga_iduloga", nullable = false)
    @JsonIgnore
    private Uloga ulogaIduloga;

}