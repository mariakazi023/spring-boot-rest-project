package com.example.komentarservice;

import com.example.komentarservice.exceptions.EntityDoesNotExistException;
import com.example.komentarservice.feign.KursProxy;
import com.example.komentarservice.feign.RezervacijaProxy;
import com.example.komentarservice.model.Komentar;
import com.example.komentarservice.model.Kur;
import com.example.komentarservice.model.Registrovankorisnik;
import com.example.komentarservice.repositories.KomentarRepo;
import com.example.komentarservice.repositories.RegKorisnikRepo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@AllArgsConstructor
public class KomentarService {

    private final KomentarRepo komentarRepo;
    private final RegKorisnikRepo regKorisnikRepo;

    private final RezervacijaProxy rezervacijaProxy;
    private final KursProxy kursProxy;

    public Komentar createComment(Komentar komentar, Integer idk, Integer idR) {
//        Boolean allowed = rezervacijaProxy.hasReservation(
//                komentar.getRegistrovankorisnikIdregistrovankorisnik().getId(),
//                komentar.getKursIdkurs().getId()
//        );

        Boolean allowed = rezervacijaProxy.hasReservation(
//                komentar.getRegistrovankorisnikIdregistrovankorisnik().getIdRegistrovanKorisnik(),
//                komentar.getKursIdkurs().getIdKurs()
                idk,idR
        );

        if (Boolean.FALSE.equals(allowed)) {
            throw new EntityDoesNotExistException("User cannot comment without a reservation for this course.");
        }
        Kur k = kursProxy.getKursByID(idk);
//       // Rezervacija r = rezervacijaProxy.getRezById(idR);
       Registrovankorisnik r = regKorisnikRepo.getOne(idR);
//
        komentar.setKursIdkurs(k);
        komentar.setRegistrovankorisnikIdregistrovankorisnik(r);
        return komentarRepo.save(komentar);
    }
//    @Transactional
//    public Komentar createComment2(Komentar komentar, Integer idk, Integer idR) {
//        Kur k = kursProxy.getKursByID(idk);
//        Registrovankorisnik r = regKorisnikRepo.getOne(idR);
//        komentar.setKursIdkurs(k);
//        komentar.setRegistrovankorisnikIdregistrovankorisnik(r);
//        return komentarRepo.save(komentar);
//    }

    public Komentar updateKursTime(Integer idk, String naslov, Integer ocena) {
        Komentar k = komentarRepo.findById(idk)
                .orElseThrow(() -> new EntityDoesNotExistException("Kurs with id: " + idk + " not found."));


        k.setNaziv(naslov);
        k.setOcena(ocena);
        return komentarRepo.save(k);
    }


    public void deleteKomentar(Integer id) {
        if(komentarRepo.findById(id).isEmpty()){
            throw new EntityDoesNotExistException("Komentar doesn't exist");
        }
        komentarRepo.deleteById(id);
    }
}
