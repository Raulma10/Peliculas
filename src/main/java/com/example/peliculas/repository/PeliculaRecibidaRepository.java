package com.example.peliculas.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.peliculas.entity.PeliculaRecibida;

public interface PeliculaRecibidaRepository extends JpaRepository<PeliculaRecibida, Long>{
    List<PeliculaRecibida> findByReceptorEmail(String email);
    List<PeliculaRecibida> findByRemitenteEmail(String email);

    Optional<PeliculaRecibida> findById(Long id);
}
