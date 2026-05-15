package com.example.peliculas.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.peliculas.entity.Pelicula;
import com.example.peliculas.entity.PeliculaRecibida;
import com.example.peliculas.entity.Usuario;
import com.example.peliculas.repository.PeliculaRecibidaRepository;
import com.example.peliculas.repository.UsuarioRepository;
import com.example.peliculas.service.PeliculaRecibidaService;

@Service
public class PeliculaRecibidaServiceImpl implements PeliculaRecibidaService{

    @Autowired
    private PeliculaRecibidaRepository peliculaRepo;
    @Autowired
    private UsuarioRepository usuarioRepo;

    @Override
    public void enviarPelicula(String emailRemitente, String emailReceptor, Pelicula pelicula) {
        Usuario remitente=usuarioRepo.findById(emailRemitente).orElseThrow();
        Usuario receptor=usuarioRepo.findById(emailReceptor).orElseThrow();
        
        PeliculaRecibida peliculaRecibida= new PeliculaRecibida(receptor, remitente, pelicula);
        peliculaRepo.save(peliculaRecibida);
    }

    @Override
    public List<PeliculaRecibida> obtenerRecibidas(String email) {
        return peliculaRepo.findByReceptorEmail(email);
    }
    
    @Override
    public List<PeliculaRecibida> obtenerEnviadas(String email) {
        return peliculaRepo.findByRemitenteEmail(email);
    }

    @Override
    public Optional<PeliculaRecibida> findById(Long id) {
        return peliculaRepo.findById(id);
    }
    
}
