package com.example.kursservis.dto;

import com.example.kursservis.model.Vrstakursa;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class KursRequest {

    @NotNull(message = "Course ID is required")
    private Integer idKurs;

    @NotBlank(message = "Start date is required")
    private LocalDate datumPocetka;

    @NotBlank(message = "Start date is required")
    private LocalDate datumKraja;

    @Size(max = 300, message = "Course description must not exceed 300 characters")
    private String nazivSlike;

    @NotNull(message = "Course type ID is required")
    private Vrstakursa vrstakursa_idVrstaKursa;


}
