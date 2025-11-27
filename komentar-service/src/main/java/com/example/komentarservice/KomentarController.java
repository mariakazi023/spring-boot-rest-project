package com.example.komentarservice;


import com.example.komentarservice.exceptions.EntityDoesNotExistException;
import com.example.komentarservice.model.Komentar;
import com.example.komentarservice.repositories.KomentarRepo;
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
@RequestMapping("/apiKom")
@RequiredArgsConstructor
public class KomentarController {

    //novi komentar ako korisnik ima rezervaciju na tom kursu

    private final KomentarService komentarService;
    private final KomentarRepo  komentarRepo;

    @PostMapping("/createComment/{idK}/{idR}")
    public ResponseEntity<Komentar> createComment(@RequestBody @Valid Komentar komentar, @PathVariable @Min(1) Integer idK, @PathVariable @Min(1) Integer idR) {
        Komentar saved = komentarService.createComment(komentar, idK, idR);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/getComments")
    public List<Komentar> getAllComments(){
        return komentarRepo.findAll();
    }

    //delete komentar

    @DeleteMapping("/deleteKomentar/{id}")
    public ResponseEntity<Void> deleteKomentar(@PathVariable Integer id) {
        komentarService.deleteKomentar(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    //update komentar

    @PatchMapping("/komentarUpdate/{idk}/{naslov}/{ocena}")
    public Komentar updateKomentar(@PathVariable @Min(1) Integer idk, @PathVariable @Valid String naslov, @PathVariable Integer ocena ) {
        return komentarService.updateKursTime(idk, naslov, ocena );
    }
    //get komentare za korisnika ili za kurs

    @GetMapping("/getKomZaKurs/{idk}")
    public List<Komentar> getKomforKurs(@PathVariable @Min(1) Integer idk) {
        if(komentarRepo.findKomentarByKurs(idk) == null){throw new EntityDoesNotExistException("Ne postoji kurs");
        }
        return komentarRepo.findKomentarByKurs(idk);
    }

    @GetMapping("/getKomforKorisnik/{idk}")
    public List<Komentar> getKomforKorisnik( @PathVariable @Min(1) Integer idk) {
        if(komentarRepo.findKomentarByKorisnik(idk) == null){throw new EntityDoesNotExistException("Ne postoji kurs");
        }
        return komentarRepo.findKomentarByKorisnik(idk);
    }
}
