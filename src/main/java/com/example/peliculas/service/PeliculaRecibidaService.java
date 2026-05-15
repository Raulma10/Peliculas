package com.example.peliculas.service;

import java.util.List;
import java.util.Optional;

import com.example.peliculas.entity.Pelicula;
import com.example.peliculas.entity.PeliculaRecibida;

public interface PeliculaRecibidaService {
    void enviarPelicula(String emailRemitente, String emailReceptor, Pelicula pelicula);
    Optional<PeliculaRecibida> findById(Long id);
    List<PeliculaRecibida> obtenerRecibidas(String email);
    List<PeliculaRecibida> obtenerEnviadas(String email);
}
