package com.example.komentarservice.repositories;

import com.example.komentarservice.model.Komentar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface KomentarRepo extends JpaRepository<Komentar,Integer> {

    @Query("select k from Komentar k where k.kursIdkurs.idKurs = :idk")
    List<Komentar> findKomentarByKurs(Integer idk);

    @Query("select k from Komentar k where k.registrovankorisnikIdregistrovankorisnik.idRegistrovanKorisnik = :idk")
    List<Komentar> findKomentarByKorisnik(Integer idk);

}
