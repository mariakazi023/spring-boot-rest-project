package com.example.kursservis.controllers;


import com.example.kursservis.exceptions.EntityDoesNotExistException;
import com.example.kursservis.exceptions.TimeNotValidException;
import com.example.kursservis.model.Kur;
import com.example.kursservis.model.Odrzavasena;
import com.example.kursservis.model.Staza;
import com.example.kursservis.model.Vrstakursa;
import com.example.kursservis.repositories.KursRepo;
import com.example.kursservis.repositories.StazaRepo;
import com.example.kursservis.repositories.VrstaKursaRepo;
import com.example.kursservis.services.KursService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@RestController
@Validated
@RequestMapping("/api")
@RequiredArgsConstructor
public class KursKontroler {

    private final KursRepo kursRepo;
    private final VrstaKursaRepo vrstaKursaRepo;
    private final KursService kursService;
    private final StazaRepo stazaRepo;

    @GetMapping("/kursevi")
    public List<Kur> getKurseve() {
        return kursRepo.findAll();
    }

    @GetMapping("/kurs/{idk}")
    public Kur getKursByID(@PathVariable @Min(1) Integer idk){
        return kursRepo.findKursByIdKurs(idk);
    }

    @GetMapping("/daysOfKurs/{idk}")
    public String getDaysOfKurs(@PathVariable @Min(1) Integer idk){
        Kur k = kursRepo.findKursByIdKurs(idk);
        if(k == null){throw new EntityDoesNotExistException("Kur doesn't exist");}
        LocalDate dateP = k.getDatumPocetka();
        LocalDate dateK = k.getDatumKraja();
        if(dateP.isAfter(dateK)){
            throw new TimeNotValidException("Date of start is after date of end, update the course info.");
        }
        long daysBetween = ChronoUnit.DAYS.between(dateK, dateP);
        return "Amount of days that the course is being held is " + daysBetween;
    }



    @GetMapping("/kurseviPoVrsti/{idk}")
    public List<Kur> getKursevePoVrsti(@PathVariable @Min(1) Integer idk) {
        if(kursService.findAllKursesByVrstaKursa(idk).isEmpty()) {
            throw new EntityDoesNotExistException("VrstaKursa doesn't have any courses");

        }
        return kursService.findAllKursesByVrstaKursa(idk);
    }

    @PostMapping("/dodajVrstuKursa")
    public ResponseEntity<Vrstakursa> addVrstaKurs(@RequestBody @Valid Vrstakursa k) {
//        Vrstakursa v = vrstaKursaRepo.findById(k.getVrstakursa_idVrstaKursa().getIdVrstaKursa())
//                .orElseThrow(() -> new RuntimeException("Vrsta kursa not found"));

        return new ResponseEntity<>(kursService.addVrstaKurs(k), HttpStatus.CREATED);
    }


    @PostMapping("/dodajKurs")
    public ResponseEntity<Kur> dodajKurs(@RequestBody @Valid Kur k) {
//        Vrstakursa v = vrstaKursaRepo.findById(k.getVrstakursa_idVrstaKursa().getIdVrstaKursa())
//                .orElseThrow(() -> new RuntimeException("Vrsta kursa not found"));

        return new ResponseEntity<>(kursService.addKurs(k), HttpStatus.CREATED);
    }

    @DeleteMapping("/deleteVrstuKursa/{id}")
    public ResponseEntity<Void> deleteVrstuKursa(@PathVariable Integer id) {
        kursService.deleteVrstaKursaById(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    //ne koristi se vise
    @PostMapping("/{idVK}/noviKursSaVrstom")
    public Kur createCourse(@RequestBody @Valid Kur request,@PathVariable @Min(1) Integer idVK) {
      return kursService.createCourse(idVK, request);
    }

    @PostMapping("/{idVK}/noviKursSaVrstomValid")
    public ResponseEntity<Kur> createCourseValid(@RequestBody @Valid Kur request,@PathVariable @Min(1) Integer idVK) {
        return new ResponseEntity<>(kursService.createCourse(idVK, request), HttpStatus.CREATED);
    }



    @PostMapping("/{idS}/{idK}/odrzavaSeNa")
    public Odrzavasena createodrzavanje(@PathVariable Integer idS, @PathVariable Integer idK) {
        return kursService.dodajOdrzavanje(idK, idS);
    }

    @PostMapping("/createStaza")
    public Staza createStaza(@RequestBody @Valid Staza request) {
        return kursService.createStaza(request);
    }



    @PatchMapping("/time/{idk}/{timeP}/{timeK}")
    public Kur updateKursTime(@PathVariable @Min(1) Integer idk, @PathVariable LocalDate timeP, @PathVariable LocalDate timeK ) {
        return kursService.updateKursTime(idk, timeP, timeK );
    }


    @GetMapping("/countKurs")
    public String getKursCount(){
        return "Broj kurseva je :" + kursRepo.count();
    }

    @GetMapping("/kurseviPoPocetnomDatumu/{dP}")
    public List<Kur> getKursevePoPocetnomDatumu(@PathVariable LocalDate dP) {
        return kursService.nadjiKursPoPocetnomDatumu(dP);
    }

    @GetMapping("/kursPoNazivu/{dP}")
    public Kur getKursPoNazivu(@PathVariable @Valid String dP) {
        return kursRepo.findOneKursByNazivSlike(dP);
    }


    //staza sa najvise kurseva
    @GetMapping("/stazaSaNajviseKurseva")
    public Staza stazaSaNajviseKurseva() {
        if(stazaRepo.getTrailWithMostKurses() == null){throw new EntityDoesNotExistException("There is no reservations for this course");}
        return stazaRepo.getTrailWithMostKurses();
    }
    //kurs sa najvise staza
    @GetMapping("/kursSaNajviseStaza")
    public Kur kursSaNajviseStaza() {
        if(kursRepo.getKursWIthMostTrails() == null){throw new EntityDoesNotExistException("There is no reservations for this course");}
        return kursRepo.getKursWIthMostTrails();
    }
    //broj kurseva za stazu
    @GetMapping("/brojKursevaZaStazu/{idS}")
    public String brojKursevaZaStazu(@PathVariable @Min(1) Integer idS){
        int count = kursService.kurseviZaStazu(idS).size();
        return "Broj kurseva za stazu " + idS + "je " + count;
    }


    //kursevi za stazu

    @GetMapping("/kurseviZaStazu/{idS}")
    public List<Kur> kurseviZaStazu(@PathVariable @Min(1) Integer idS){
        return kursService.kurseviZaStazu(idS);
    }

    @GetMapping("/staze")
    public List<Staza> staze(){
        return stazaRepo.findAll();
    }

    @GetMapping("/stazeZaKurs/{id}")
    public List<Staza> staze(@PathVariable  @Min(1) Integer id){
        if(stazaRepo.getStazeZaKurs(id).isEmpty()){throw new EntityDoesNotExistException("There is no staza for this course");}
        return stazaRepo.getStazeZaKurs(id);
    }

//    @GetMapping("/getDatumiZaKurs/{naziv}")
//    public List<LocalDate> getDatumiZaKurs(@PathVariable String naziv) {
//        return kursService.datumZaKurs(naziv);
//    }


}
