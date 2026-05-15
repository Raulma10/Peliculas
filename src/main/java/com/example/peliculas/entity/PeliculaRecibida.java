package com.example.peliculas.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

@Entity
@Table(name="peliculas_recibidas")
@NoArgsConstructor
public class PeliculaRecibida {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="email_receptor", referencedColumnName="email")
    private Usuario receptor;
    @ManyToOne
    @JoinColumn(name="email_remitente", referencedColumnName="email")
    private Usuario remitente;
    @ManyToOne
    @JoinColumn(name="pelicula_id", referencedColumnName="id")
    private Pelicula pelicula;

    private LocalDateTime fecha;

    private Integer puntuacion;
    
    public PeliculaRecibida(Usuario receptor, Usuario remitente, Pelicula pelicula) {
        this.receptor = receptor;
        this.remitente = remitente;
        this.pelicula = pelicula;
        this.fecha=LocalDateTime.now();
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getReceptor() {
        return receptor;
    }

    public void setReceptor(Usuario receptor) {
        this.receptor = receptor;
    }

    public Usuario getRemitente() {
        return remitente;
    }

    public void setRemitente(Usuario remitente) {
        this.remitente = remitente;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public void setPelicula(Pelicula pelicula) {
        this.pelicula = pelicula;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public Integer getPuntuacion() {
    return puntuacion;
    }

    public void setPuntuacion(Integer puntuacion) {
        this.puntuacion = puntuacion;
    }
}
