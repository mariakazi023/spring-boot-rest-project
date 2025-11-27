package com.example.komentarservice.feign;

import com.example.komentarservice.model.Rezervacija;
import jakarta.validation.constraints.Min;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("reservation-service")
public interface RezervacijaProxy {


    @GetMapping("/apiRez/hasReservation/{korisnikId}/{kursId}")
    public Boolean hasReservation(
            @PathVariable @Min(1) Integer korisnikId,
            @PathVariable @Min(1) Integer kursId);

    @GetMapping("/getRezById/{idR}")
    public Rezervacija getRezById(@PathVariable @Min(1) Integer idR);
}
