package com.example.komentarservice.repositories;

import com.example.komentarservice.model.Registrovankorisnik;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegKorisnikRepo extends JpaRepository<Registrovankorisnik,Integer> {
}
