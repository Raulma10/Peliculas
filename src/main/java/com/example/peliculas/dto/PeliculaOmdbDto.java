package com.example.peliculas.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PeliculaOmdbDto {
    
    @JsonProperty("Title")
    private String titulo;
    
    @JsonProperty("Year")
    private String fecha;
    
    @JsonProperty("Director")
    private String director;
    
    @JsonProperty("Runtime")
    private String duracion;
   
    @JsonProperty("imdbID")
    private String imdbID;
   
    @JsonProperty("Poster")
    private String poster;
    
    @JsonProperty("Plot")
    private String sinopsis;

    @JsonProperty("Genre")
    private String genero;

    @JsonProperty("Actors")
    private String actores;

    @JsonProperty("Writer")
    private String guionistas;

    @JsonProperty("Language")
    private String idioma;

    @JsonProperty("Country")
    private String pais;

    @JsonProperty("imdbRating")
    private String puntuacionImdb;

    @JsonProperty("imdbVotes")
    private String votosImdb;


    public PeliculaOmdbDto(){}

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public String getImdbID() {
        return imdbID;
    }

    public void setImdbID(String imdbID) {
        this.imdbID = imdbID;
    }

    public String getPoster() {
        return poster;
    }

    public void setPoster(String poster) {
        this.poster = poster;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getActores() {
        return actores;
    }

    public void setActores(String actores) {
        this.actores = actores;
    }

    public String getGuionistas() {
        return guionistas;
    }

    public void setGuionistas(String guionistas) {
        this.guionistas = guionistas;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getPuntuacionImdb() {
        return puntuacionImdb;
    }

    public void setPuntuacionImdb(String puntuacionImdb) {
        this.puntuacionImdb = puntuacionImdb;
    }

    public String getVotosImdb() {
        return votosImdb;
    }

    public void setVotosImdb(String votosImdb) {
        this.votosImdb = votosImdb;
    }
    
}
