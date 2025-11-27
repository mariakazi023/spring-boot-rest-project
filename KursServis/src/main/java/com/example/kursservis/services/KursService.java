package com.example.kursservis.services;


import com.example.kursservis.exceptions.EntityDoesNotExistException;
import com.example.kursservis.exceptions.TimeNotValidException;
import com.example.kursservis.model.Kur;
import com.example.kursservis.model.Odrzavasena;
import com.example.kursservis.model.Staza;
import com.example.kursservis.model.Vrstakursa;
import com.example.kursservis.repositories.KursRepo;
import com.example.kursservis.repositories.OdrzavaSeNaRepo;
import com.example.kursservis.repositories.StazaRepo;
import com.example.kursservis.repositories.VrstaKursaRepo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class KursService {


    private KursRepo kursRepo;
    private VrstaKursaRepo vrstaKursaRepo;
    private StazaRepo stazaRepo;
    private OdrzavaSeNaRepo  odrzavaSeNaRepo;

    public List<Kur> findAllKursesByVrstaKursa(Integer idk) {

        return kursRepo.findAllKursesByVrstakursa_idVrstaKursa(idk);
    }

    public Kur addKurs(Kur k) {
        return kursRepo.save(k);
    }

    public Vrstakursa addVrstaKurs(Vrstakursa k) {
        return vrstaKursaRepo.save(k);
    }

    public Staza addStaza(Staza k) {
        return stazaRepo.save(k);
    }

    public Odrzavasena dodajOdrzavanje(Integer idk, Integer ids) {
        Kur k = kursRepo.findById(idk)
                .orElseThrow(() -> new EntityDoesNotExistException("Kurs not found"));
        Staza s = stazaRepo.findById(ids).orElseThrow(() -> new EntityDoesNotExistException("Staza not found"));
        Odrzavasena novi = new  Odrzavasena();
        novi.setKurs_idKurs(k);
        novi.setStaza_idStaza(s);

        return odrzavaSeNaRepo.save(novi);
    }

    public void deleteVrstaKursaById(Integer id) {
        if(vrstaKursaRepo.findById(id).isEmpty()){
            throw new EntityDoesNotExistException("VrstaKursa doesn't exist");
        }
        vrstaKursaRepo.deleteById(id);
    }

    @Transactional
    public Kur createCourse(Integer idVK, Kur request) {
        Vrstakursa type = vrstaKursaRepo.findById(idVK)
                .orElseThrow(() -> new EntityDoesNotExistException("Type of course not found"));

        Kur course = new Kur();
        course.setDatumKraja(request.getDatumKraja());
        course.setDatumPocetka(request.getDatumPocetka());
        course.setNazivSlike(request.getNazivSlike());
        course.setVrstakursa_idVrstaKursa(type);
        return kursRepo.save(course);
    }

    @Transactional
    public Staza createStaza(Staza request) {

        Staza s = new Staza();
        s.setNaziv(request.getNaziv());
        return stazaRepo.save(s);
    }


    public Kur updateKursTime(Integer idk, LocalDate timeP, LocalDate timeK) {
        Kur k = kursRepo.findById(idk)
                .orElseThrow(() -> new EntityDoesNotExistException("Kurs with id: " + idk + " not found."));

        if (timeP.isAfter(timeK) || timeK.isBefore(timeP)) {
            throw new TimeNotValidException("The start time should not be after end date: " + timeP + ".");
        }
        k.setDatumPocetka(timeP);
        k.setDatumKraja(timeK);
        return kursRepo.save(k);
    }

    public List<Kur> nadjiKursPoPocetnomDatumu(LocalDate d){
        if(kursRepo.findKursByDatumPocetka(d) == null){
            throw new TimeNotValidException("ne postoji kurs sa tim pocetnim datumom");
        }
        return kursRepo.findKursByDatumPocetka(d);
    }

    public List<LocalDate> datumZaKurs(String naziv) {
        Kur k = kursRepo.findKursByNazivSlike(naziv);
        List<LocalDate> datumi = new ArrayList<>();
        datumi.add(k.getDatumPocetka());
        datumi.add(k.getDatumKraja());
        return datumi;
    }

    public List<Kur> kurseviZaStazu (Integer id) {
        if(stazaRepo.findById(id).isEmpty()){throw new EntityDoesNotExistException("Staza not found");}
        return kursRepo.getKursesForStaza(id);
    }

//    public List<Kur> stazeZaKurs (Integer id) {
//        if(stazaRepo.findById(id).isEmpty()){throw new EntityDoesNotExistException("Staza not found");}
//        return kursRepo.getKursesForStaza(id);
//    }

//    public List<Kur> datumiZaKurseve (String n){
//        return kursRepo.findKursByNazivSlike(n);
//    }
}
