package com.example.reservationservice.repositories;

import com.example.reservationservice.model.Kur;
import com.example.reservationservice.model.Registrovankorisnik;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface RegKorRepo extends JpaRepository<Registrovankorisnik,Integer> {

    @Query("select r from Registrovankorisnik r  where r.idRegistrovanKorisnik =:id  ")
    Registrovankorisnik getKorisnikById(Integer id);



}
