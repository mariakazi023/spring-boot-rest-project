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
@Table(name = "rezervacija")
public class Rezervacija {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRezervacija", nullable = false)
    private Integer id;

    @Size(max = 45)
    @Column(name = "imaOpremu", length = 45)
    private String imaOpremu;

    @Size(max = 45)
    @Column(name = "skiPass", length = 45)
    private String skiPass;

    @Size(max = 45)
    @Column(name = "brojDece", length = 45)
    private String brojDece;

    @Size(max = 45)
    @Column(name = "brojOdraslih", length = 45)
    private String brojOdraslih;

    @Column(name = "datumPolaska")
    private LocalDate datumPolaska;

    @Column(name = "datumZavrsetka")
    private LocalDate datumZavrsetka;

    @Size(max = 45)
    @Column(name = "imeStaze", length = 45)
    private String imeStaze;

    @Size(max = 45)
    @Column(name = "brojTelefona", length = 45)
    private String brojTelefona;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "Kurs_idKurs", nullable = false)
    @JsonIgnore
    private Kur kursIdkurs;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "registrovankorisnik_idRegistrovanKorisnik", nullable = false)
    private Registrovankorisnik registrovankorisnikIdregistrovankorisnik;

}