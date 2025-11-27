package com.example.komentarservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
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
    private Integer id;

    @Size(max = 45)
    @Column(name = "naziv", length = 45)
    private String naziv;

    @Size(max = 45)
    @Column(name = "nazivSlike", length = 45)
    private String nazivSlike;

}