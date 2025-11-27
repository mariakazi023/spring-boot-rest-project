package com.example.reservationservice.repositories;

import com.example.reservationservice.model.Kur;
import com.example.reservationservice.model.Registrovankorisnik;
import com.example.reservationservice.model.Rezervacija;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RezervacijaRepo extends JpaRepository<Rezervacija,Integer> {
    List<Rezervacija> findAllByKursIdkurs(Kur kursIdkurs);

//    List<Rezervacija> findAllByRegistrovankorisnik_idRegistrovanKorisnik(Registrovankorisnik registrovankorisnik_idRegistrovanKorisnik);

    @Query("select r from Rezervacija r where r.kursIdkurs =:id")
    List<Rezervacija> findByKursIdkurs(Integer id);

    @Query("select r from Rezervacija r where r.registrovankorisnik_idRegistrovanKorisnik.idRegistrovanKorisnik =:id")
    List<Rezervacija> findByRegKorisk(Integer id);


    @Query("SELECT r.kursIdkurs FROM Rezervacija r GROUP BY r.kursIdkurs ORDER BY COUNT(r.kursIdkurs) DESC LIMIT 1")
    Kur getKursWIthMostRez();

    @Query("SELECT r.registrovankorisnik_idRegistrovanKorisnik FROM Rezervacija r GROUP BY r.registrovankorisnik_idRegistrovanKorisnik ORDER BY COUNT(r.registrovankorisnik_idRegistrovanKorisnik) DESC LIMIT 1")
    Registrovankorisnik getKorisnikWIthMostRez();


    @Query(" SELECT CASE WHEN COUNT(r) > 0 THEN true ELSE false END FROM Rezervacija r WHERE r.registrovankorisnik_idRegistrovanKorisnik.idRegistrovanKorisnik = :korisnikId AND r.kursIdkurs.idKurs = :kursId")
    boolean hasReservation(Integer korisnikId, Integer kursId);

    @Query("select k from Rezervacija k where k.id = :idk")
    Rezervacija findRezByIdKurs(Integer idk);

//    boolean existsByRegistrovankorisnik_idRegistrovanKorisnik(Registrovankorisnik registrovankorisnik);
//    boolean existsByRegistrovankorisnik_idRegistrovanKorisnikAndKursIdkurs(Integer registrovankorisnik_idRegistrovanKorisnik, Integer kursIdkurs);
}
