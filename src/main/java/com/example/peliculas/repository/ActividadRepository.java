package com.example.peliculas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.peliculas.entity.Actividad;

public interface ActividadRepository extends JpaRepository<Actividad, Long> {
    List<Actividad> findAllByOrderByFechaDesc();
}