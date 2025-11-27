package com.example.kursservis.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "staza")
public class Staza {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idStaza", nullable = false)
    private Integer idStaza;

    @NotBlank
    @Column(name = "naziv", length = 45)
    private String naziv;

}