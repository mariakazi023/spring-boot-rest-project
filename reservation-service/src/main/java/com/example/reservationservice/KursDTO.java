package com.example.reservationservice;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Builder
public class KursDTO {
    private Integer idKurs;
    private LocalDate datumPocetka;

    private LocalDate datumKraja;

    private String nazivSlike;
    private String vrstakursa_idVrstaKursa;
//    private Vrstakursa vrstakursa_idVrstaKursa;
}
