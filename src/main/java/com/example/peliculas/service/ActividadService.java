package com.example.peliculas.service;

import java.util.List;

import com.example.peliculas.entity.Actividad;

public interface ActividadService {
    public void registrar(String texto, String usuario);

    public List<Actividad> obtenerMuro();
}
