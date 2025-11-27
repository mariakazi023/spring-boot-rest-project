package com.example.kursservis.repositories;

import com.example.kursservis.model.Odrzavasena;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OdrzavaSeNaRepo extends JpaRepository<Odrzavasena, Integer> {
}
