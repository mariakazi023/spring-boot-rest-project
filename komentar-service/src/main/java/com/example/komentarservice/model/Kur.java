package com.example.komentarservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "kurs")
public class Kur {
    @Id
    @Column(name = "idKurs", nullable = false)
    private Integer idKurs;

    @Column(name = "datumPocetka")
    private LocalDate datumPocetka;

    @Column(name = "datumKraja")
    private LocalDate datumKraja;

    @Size(max = 45)
    @Column(name = "nazivSlike", length = 45)
    private String nazivSlike;

}