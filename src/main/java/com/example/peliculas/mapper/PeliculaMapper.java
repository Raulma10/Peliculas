package com.example.peliculas.mapper;

import org.springframework.stereotype.Component;

import com.example.peliculas.dto.PeliculaOmdbDto;
import com.example.peliculas.entity.Pelicula;

@Component
public class PeliculaMapper {
    
    public Pelicula toEntity(PeliculaOmdbDto dto){
    Pelicula pelicula=new Pelicula();

    pelicula.setImdbID(dto.getImdbID());
    pelicula.setTitulo(dto.getTitulo());
    pelicula.setDirector(dto.getDirector());
    pelicula.setFecha(dto.getFecha());
    pelicula.setDuracion(dto.getDuracion());
    pelicula.setPoster(dto.getPoster());
    pelicula.setSinopsis(dto.getSinopsis());
    pelicula.setGenero(dto.getGenero());
    pelicula.setActores(dto.getActores());
    pelicula.setGuionistas(dto.getGuionistas());
    pelicula.setIdioma(dto.getIdioma());
    pelicula.setPais(dto.getPais());
    pelicula.setPuntuacionImdb(dto.getPuntuacionImdb());
    pelicula.setVotosImdb(dto.getVotosImdb());

    return pelicula;
    }
    
}
