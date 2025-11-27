package com.example.komentarservice.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "komentar")
public class Komentar {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idKomentar", nullable = false)
    private Integer id;

    @Column(name = "datum")
    private LocalDate datum;

    @Size(max = 50, message = "Predugacak naslov")
    @NotBlank
    @Size(max = 45)
    @Column(name = "naziv", length = 45)
    private String naziv;

    @NotBlank
    @Size(max = 200)
    @Column(name = "sadrzaj", length = 200)
    private String sadrzaj;

    @NotNull
    @Column(name = "ocena")
    private Integer ocena;

 //   @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "registrovankorisnik_idRegistrovanKorisnik", nullable = false)
    @JsonIgnore
    private Registrovankorisnik registrovankorisnikIdregistrovankorisnik;

 //   @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "kurs_idKurs", nullable = false)
    @JsonIgnore
    private Kur kursIdkurs;

}