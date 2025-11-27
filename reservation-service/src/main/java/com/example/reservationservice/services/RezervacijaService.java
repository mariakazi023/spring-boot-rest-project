package com.example.reservationservice.services;

import com.example.reservationservice.KursDTO;
import com.example.reservationservice.exceptions.EntityDoesNotExistException;
import com.example.reservationservice.exceptions.TimeNotValidException;
import com.example.reservationservice.feign.KursProxy;
import com.example.reservationservice.model.Kur;
import com.example.reservationservice.model.Registrovankorisnik;
import com.example.reservationservice.model.Rezervacija;
import com.example.reservationservice.repositories.RegKorRepo;
import com.example.reservationservice.repositories.RezervacijaRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.rmi.registry.Registry;
import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class RezervacijaService {
    private final RezervacijaRepo rezervacijaRepo;
    private final KursProxy kursProxy;
    private final RegKorRepo regKorRepo;

    public List<Rezervacija> getRezervacije(){
        return rezervacijaRepo.findAll();
    }
//    public List<Rezervacija> getRezervacijeByIdKurs(Integer idKurs){
//    }

//    public Rezervacija saveRez(Integer idK, Integer idV, Rezervacija rez){
//
//        KursDTO kdto = kursProxy.createCourse(idV)
//    }


    public Rezervacija addRez(Integer idKor, Integer idKurs, Rezervacija r) {
        Kur course = kursProxy.getKursByID(idKurs); // check if course exists
        //if (course == null) throw new EntityDoesNotExistException("Course not found");
        Registrovankorisnik reg =  regKorRepo.getKorisnikById(idKor);

        r.setKursIdkurs(course);
        r.setRegistrovankorisnik_idRegistrovanKorisnik(reg);

        r.setBrojDece(r.getBrojDece());
        r.setBrojOdraslih(r.getBrojOdraslih());
        r.setDatumPolaska(r.getDatumPolaska());
        r.setDatumZavrsetka(r.getDatumZavrsetka());
        r.setImaOpremu(r.getImaOpremu());
        r.setImeStaze(r.getImeStaze());
        r.setSkiPass(r.getSkiPass());
        return rezervacijaRepo.save(r);
    }

    public Integer getNumberOfRezZaKurs(Kur id){
        List<Rezervacija> rezervacijas= rezervacijaRepo.findAllByKursIdkurs(id);

        return rezervacijas.size();
    }

    public List<Rezervacija> getRezervacijeZaKurs (Kur id){
        return rezervacijaRepo.findAllByKursIdkurs(id);
    }

    //brisanje rezervacije
    public void deleteRezById(Integer id) {
        if(rezervacijaRepo.findById(id).isEmpty()){
            throw new EntityDoesNotExistException("Rezervacija doesn't exist");
        }
        rezervacijaRepo.deleteById(id);
    }

    //postoji korisnik sa rezervacijom
    public boolean hasReservation(Integer korisnikId, Integer kursId) {
        return rezervacijaRepo.hasReservation(korisnikId, kursId);
    }

    //test za exception
    public Rezervacija updateRezTime(Integer idk, LocalDate timeP, LocalDate timeK) {
        Rezervacija k = rezervacijaRepo.findById(idk)
                .orElseThrow(() -> new EntityDoesNotExistException("Rezervacija with id: " + idk + " not found."));

        if (timeP.isAfter(timeK) || timeK.isBefore(timeP)) {
            throw new TimeNotValidException("The start time should not be after end date: " + timeP + ".");
        }
        k.setDatumPolaska(timeP);
        k.setDatumZavrsetka(timeK);
        return rezervacijaRepo.save(k);
    }


//    public Kur getMostReservations(Integer id){
//        int count = rezervacijaRepo.findAllByKursIdkurs(id);
//    }
}
