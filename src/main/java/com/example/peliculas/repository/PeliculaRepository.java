package com.example.peliculas.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.peliculas.entity.Pelicula;

@Repository
public interface PeliculaRepository extends JpaRepository<Pelicula, String>{
    boolean existsById(String imdbID);
    Pelicula findByTituloContainingIgnoreCase(String titulo);
}
