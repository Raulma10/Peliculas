package com.example.peliculas.service;


import com.example.peliculas.dto.PeliculaOmdbDto;
import com.example.peliculas.dto.ResultadoBusquedaDto;

public interface OmdbService {
    PeliculaOmdbDto buscarPelicula(String titulo);
    ResultadoBusquedaDto buscarPeliculas(String titulo);
    PeliculaOmdbDto buscarPorId(String imdbID);
}
