package com.example.reservationservice.controllers;


import com.example.reservationservice.exceptions.EntityDoesNotExistException;
import com.example.reservationservice.feign.KursProxy;
import com.example.reservationservice.model.Kur;
import com.example.reservationservice.model.Registrovankorisnik;
import com.example.reservationservice.model.Rezervacija;
import com.example.reservationservice.repositories.RegKorRepo;
import com.example.reservationservice.repositories.RezervacijaRepo;
import com.example.reservationservice.services.RezervacijaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@Validated
@RequestMapping("/apiRez")
@RequiredArgsConstructor
public class ReservationController {

    private final RezervacijaService rezervacijas;
    private final RezervacijaRepo rezervacijaRepo;
    private final RegKorRepo regKorRepo;
    private final KursProxy proxy;

    @PostMapping("/sacuvajRezervaciju/{idK}/{idR}")
    public Rezervacija createCourse(@PathVariable @Min(1) Integer idK, @PathVariable @Min(1) Integer idR, @RequestBody @Valid Rezervacija request) {
        return rezervacijas.addRez(idR, idK, request);
    }

    @GetMapping("/getRezervacije")
    public List<Rezervacija> getAllRez() {
        return rezervacijaRepo.findAll();
    }

    @GetMapping("/getRezById/{idR}")
    public Rezervacija getRezById(@PathVariable @Min(1) Integer idR) {
        return rezervacijaRepo.findRezByIdKurs(idR);
    }

    @GetMapping("/brojRezervacija/{idK}")
    public String brojRezervacija (@PathVariable @Min(1) Integer idK){
        Kur n = proxy.getKursByID(idK);
        return "Broj rezervacija za kurs " + n.getNazivSlike() + " je "+ rezervacijas.getNumberOfRezZaKurs(n);
    }

    @GetMapping("/rezZaKurs/{idK}")
    public List<Rezervacija> getRezZaKurs(@PathVariable @Min(1) Integer idK){
        Kur n = proxy.getKursByID(idK);
        if(rezervacijas.getRezervacijeZaKurs(n) == null){
           throw new EntityDoesNotExistException("Theres no reservations for this course");
       }
        return rezervacijas.getRezervacijeZaKurs(n);
    }



    //broj rezervacija za korisnika

    @GetMapping("/rezZaKorisnik/{idK}")
    public List<Rezervacija> getRezZaKorisnik(@PathVariable @Min(1) Integer idK){
      //  Registrovankorisnik n = regKorRepo.getKorisnikById(idK);
        if(rezervacijaRepo.findByRegKorisk(idK) == null){
            throw new EntityDoesNotExistException("Theres no reservations for this course");
        }
        return rezervacijaRepo.findByRegKorisk(idK);
    }

    //korisnik ima rezervaciju
    @GetMapping("/hasReservation/{korisnikId}/{kursId}")
    public ResponseEntity<Boolean> hasReservation(
            @PathVariable @Min(1) Integer korisnikId,
            @PathVariable @Min(1) Integer kursId) {

        boolean exists = rezervacijas.hasReservation(korisnikId, kursId);
        return ResponseEntity.ok(exists);
    }





    //kurs sa najvise rezervacija

    @GetMapping("/kursSaNajviseRez")
    public Kur kursSaNajviseRez() {
        if(rezervacijaRepo.getKursWIthMostRez() == null){throw new EntityDoesNotExistException("There is no reservations for this course");}
       return rezervacijaRepo.getKursWIthMostRez();
    }

    // korisnik sa najvise rezervacija
    @GetMapping("/korisnikSaNajviseRez")
    public Registrovankorisnik korisnikSaNajviseRez() {
        if(rezervacijaRepo.getKorisnikWIthMostRez() == null){throw new EntityDoesNotExistException("There is no reservations for this course");}
        return rezervacijaRepo.getKorisnikWIthMostRez();
    }
    //crud
    @DeleteMapping("/deleteRez/{id}")
    public ResponseEntity<Void> deleterez(@PathVariable @Min(1) Integer id) {
        rezervacijas.deleteRezById(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PatchMapping("/rezTime/{idk}/{timeP}/{timeK}")
    public Rezervacija updateRezTime(@PathVariable @Min(1) Integer idk, @PathVariable LocalDate timeP, @PathVariable LocalDate timeK ) {
        return rezervacijas.updateRezTime(idk, timeP, timeK );
    }

}
