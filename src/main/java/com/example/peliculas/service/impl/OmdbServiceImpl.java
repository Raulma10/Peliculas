package com.example.peliculas.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.example.peliculas.dto.PeliculaOmdbDto;
import com.example.peliculas.dto.ResultadoBusquedaDto;
import com.example.peliculas.service.OmdbService;

@Service
public class OmdbServiceImpl implements OmdbService{
    private final String API_KEY = "254094e3";

    @Override
    public PeliculaOmdbDto buscarPelicula(String titulo) {

        RestTemplate restTemplate = new RestTemplate();

        String url = UriComponentsBuilder
                .fromUriString("https://www.omdbapi.com/")
                .queryParam("apikey", API_KEY)
                .queryParam("t", titulo)
                .toUriString();

        return restTemplate.getForObject(url, PeliculaOmdbDto.class);
    }

    @Override
    public PeliculaOmdbDto buscarPorId(String imdbID) {
        RestTemplate restTemplate = new RestTemplate();

        String url = UriComponentsBuilder
                .fromUriString("https://www.omdbapi.com/")
                .queryParam("apikey", API_KEY)
                .queryParam("i", imdbID)
                .toUriString();

        return restTemplate.getForObject(url, PeliculaOmdbDto.class);
    }

    @Override
public ResultadoBusquedaDto buscarPeliculas(String titulo) {

    RestTemplate restTemplate = new RestTemplate();

    String url = UriComponentsBuilder
            .fromUriString("https://www.omdbapi.com/")
            .queryParam("apikey", API_KEY)
            .queryParam("s", titulo)
            .toUriString();

    return restTemplate.getForObject(
            url,
            ResultadoBusquedaDto.class
    );
}
}
