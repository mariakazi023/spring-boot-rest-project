package com.example.kursservis.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "odrzavasena")
public class Odrzavasena {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idodrzavaSeNa", nullable = false)
    private Integer idodrzavaSeNa;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "staza_idStaza", nullable = false)
    @JsonIgnore
    private Staza staza_idStaza;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "kurs_idKurs", nullable = false)
    @JsonIgnore
    private Kur kurs_idKurs;

}