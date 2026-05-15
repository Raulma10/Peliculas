package com.example.peliculas.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.peliculas.entity.Pelicula;
import com.example.peliculas.entity.Usuario;
import com.example.peliculas.repository.PeliculaRepository;
import com.example.peliculas.service.PeliculaService;
import com.example.peliculas.service.UsuarioService;

import jakarta.transaction.Transactional;

@Service
public class PeliculaServiceImpl implements PeliculaService {

    @Autowired
    private PeliculaRepository peliculaRepo;
    @Autowired
    private UsuarioService usuarioService;

    @Override
    public List<Pelicula> findAll() {
        return peliculaRepo.findAll();
    }
    @Override
    public Pelicula findByTitulo(String titulo){
        String tituloSinEspacios = titulo.trim().replaceAll("\\s+", " ");
        return peliculaRepo.findByTituloContainingIgnoreCase(tituloSinEspacios);
    }

    @Override
    public void save(Pelicula pelicula) {
        peliculaRepo.save(pelicula);
    }
    @Transactional
    public void guardarPeliculaUsuario(String email, String imdbID) {
        Optional<Pelicula> peliculaBuscada=peliculaRepo.findById(imdbID);
        Pelicula pelicula=peliculaBuscada.get();
        Usuario usuario = usuarioService.findById(email)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuario.getPeliculasFav().add(pelicula);
        
    }

    @Override
    public Optional<Pelicula> findById(String imdbID) {
        return peliculaRepo.findById(imdbID);
    }

    @Override
    public void delete(String imdbID) {
        peliculaRepo.deleteById(imdbID);
    }
    
}
