package com.example.kursservis.repositories;

import com.example.kursservis.model.Kur;
import com.example.kursservis.model.Staza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface KursRepo extends JpaRepository<Kur,Integer> {


//    @Query("select k from Kur k where k.vrstaKursa.idVrstaKursa =:id")
//    List<Kur> findAllKursesByVrstaId (@Param("id")Integer idVk);

    @Query("select k from Kur k where k.vrstakursa_idVrstaKursa.idVrstaKursa = :idk")
    List<Kur> findAllKursesByVrstakursa_idVrstaKursa(Integer idk);


    @Query("select k from Kur k where k.idKurs = :idk")
    Kur findKursByIdKurs(Integer idk);


    @Query("select k from Kur k where k.datumPocetka = :datumP")
    List<Kur> findKursByDatumPocetka(LocalDate datumP);

    @Query("select k.datumPocetka,k.datumKraja from Kur k where k.nazivSlike = :naziv")
    Kur findKursByNazivSlike(String naziv);

    @Query("select k from Kur k where k.nazivSlike = :naziv")
    Kur findOneKursByNazivSlike(String naziv);

    @Query("SELECT r.kurs_idKurs FROM Odrzavasena r GROUP BY r.kurs_idKurs ORDER BY COUNT(r.staza_idStaza) DESC LIMIT 1")
    Kur getKursWIthMostTrails();

    @Query("SELECT o.kurs_idKurs FROM Odrzavasena o WHERE o.staza_idStaza.idStaza = :id")
    List<Kur> getKursesForStaza(Integer id);

}
