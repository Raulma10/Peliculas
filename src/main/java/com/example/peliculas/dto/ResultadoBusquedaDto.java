package com.example.peliculas.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ResultadoBusquedaDto {

    @JsonProperty("Search")
    private List<PeliculaOmdbDto> peliculas;

    public ResultadoBusquedaDto() {}

    public List<PeliculaOmdbDto> getPeliculas() {
        return peliculas;
    }

    public void setPeliculas(List<PeliculaOmdbDto> peliculas) {
        this.peliculas = peliculas;
    }
}