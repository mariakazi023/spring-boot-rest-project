package com.example.komentarservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "uloga")
public class Uloga {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "iduloga", nullable = false)
    private Integer id;

    @Size(max = 45)
    @Column(name = "naziv", length = 45)
    private String naziv;

}