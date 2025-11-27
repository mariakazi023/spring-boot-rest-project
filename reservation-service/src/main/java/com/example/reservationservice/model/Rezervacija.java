package com.example.reservationservice.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "rezervacija")
public class Rezervacija {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRezervacija", nullable = false)
    private Integer id;

    @NotBlank
    @Column(name = "imaOpremu", length = 45)
    private String imaOpremu;

    @NotBlank
    @Column(name = "skiPass", length = 45)
    private String skiPass;

    @NotBlank
    @Column(name = "brojDece", length = 45)
    private String brojDece;

    @NotBlank
    @Column(name = "brojOdraslih", length = 45)
    private String brojOdraslih;

    @Column(name = "datumPolaska")
    private LocalDate datumPolaska;

    @Column(name = "datumZavrsetka")
    private LocalDate datumZavrsetka;

    @NotBlank
    @Column(name = "imeStaze", length = 45)
    private String imeStaze;

    @NotBlank
    @Column(name = "brojTelefona", length = 45)
    private String brojTelefona;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "Kurs_idKurs", nullable = false)
    @JsonIgnore
    private Kur kursIdkurs;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "registrovankorisnik_idRegistrovanKorisnik", nullable = false)
    @JsonIgnore
    private Registrovankorisnik registrovankorisnik_idRegistrovanKorisnik;

}