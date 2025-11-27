package com.example.kursservis.model;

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
@Table(name = "kurs")
public class Kur {

//    @NotNull
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idKurs", nullable = false)
    private Integer idKurs;


    @Column(name = "datumPocetka")
    private LocalDate datumPocetka;


    @Column(name = "datumKraja")
    private LocalDate datumKraja;

    @Size(max = 300, message = "Course description must not exceed 300 characters")
    @Column(name = "nazivSlike", length = 45)
    private String nazivSlike;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vrstakursa_idVrstaKursa", nullable = false)
    @JsonIgnore
    private Vrstakursa vrstakursa_idVrstaKursa;

}