package com.example.peliculas.service;

import java.util.List;
import java.util.Optional;

import com.example.peliculas.entity.Pelicula;

public interface PeliculaService {
    List<Pelicula> findAll();
	Pelicula findByTitulo(String titulo);
	void save(Pelicula pelicula);
	void guardarPeliculaUsuario(String email, String imdbID);
	Optional<Pelicula> findById(String imdbID);
	void delete(String imdbID);
}
