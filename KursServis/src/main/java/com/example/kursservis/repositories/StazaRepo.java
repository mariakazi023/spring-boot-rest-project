package com.example.kursservis.repositories;

import com.example.kursservis.model.Kur;
import com.example.kursservis.model.Staza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StazaRepo extends JpaRepository<Staza, Integer> {


    @Query("SELECT r.staza_idStaza FROM Odrzavasena r GROUP BY r.staza_idStaza ORDER BY COUNT(r.kurs_idKurs) DESC LIMIT 1")
    Staza getTrailWithMostKurses();


    @Query("SELECT o.staza_idStaza FROM Odrzavasena o WHERE o.kurs_idKurs.idKurs = :id")
    List<Staza> getStazeZaKurs(Integer id);

}
