package com.example.peliculas.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "peliculas")
public class Pelicula {
	
	@Id
	@Column(name = "id")
	private String imdbID;
	
	@Column(name = "titulo")
	private String titulo;
	
	@Column(name = "director")
	private String director;

	@Column(name = "genero")
	private String genero;

	@Column(name = "fecha")
	private String fecha;
	
	@Column(name = "duracion")
	private String duracion;

	@Column(name = "sinopsis")
	private String sinopsis;

	@Column(name = "idioma")
	private String idioma;

	@Column(name = "pais")
	private String pais;

	@Column(name = "actores")
	private String actores;

	@Column(name = "guionistas")
	private String guionistas;
 
	

	@Column(name = "poster")
	private String poster;

	@Column(name = "puntuacion_imdb")
	private String puntuacionImdb;

	@Column(name = "votos_imdb")
	private String votosImdb;

	@ManyToMany(mappedBy = "peliculasFav")
	private List<Usuario> usuarios = new ArrayList<>();


    public Pelicula(String imdbID, String titulo, String director, String fecha, String duracion, String poster,
                 String sinopsis, String genero, String actores, String guionistas,
                 String idioma, String pais, String puntuacionImdb, String votosImdb) {

		this.imdbID = imdbID;
		this.titulo = titulo;
		this.director = director;
		this.fecha = fecha;
		this.duracion = duracion;
		this.poster = poster;
		this.sinopsis = sinopsis;
		this.genero = genero;
		this.actores = actores;
		this.guionistas = guionistas;
		this.idioma = idioma;
		this.pais = pais;
		this.puntuacionImdb = puntuacionImdb;
		this.votosImdb = votosImdb;
	}
	
	public Pelicula() {}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDirector() {
		return director;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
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

	@Override
	public String toString() {
		return "Pelicula [imdbID=" + imdbID + ", Titulo=" + titulo + ", Director=" + director + ", Fecha=" + fecha
				+ ", Duracion=" + duracion + ", Poster=" + poster + "]";
	}

}
