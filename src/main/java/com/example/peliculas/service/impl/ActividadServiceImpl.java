package com.example.peliculas.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.peliculas.entity.Actividad;
import com.example.peliculas.repository.ActividadRepository;
import com.example.peliculas.service.ActividadService;

@Service
public class ActividadServiceImpl implements  ActividadService{

    @Autowired
    private ActividadRepository actividadRepo;

    @Override
    public void registrar(String texto, String usuario) {
        actividadRepo.save(new Actividad(texto, usuario));    }

    @Override
    public List<Actividad> obtenerMuro() {
        return actividadRepo.findAllByOrderByFechaDesc();
    }
    
}
