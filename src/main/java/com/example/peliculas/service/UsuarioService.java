package com.example.peliculas.service;

import java.util.List;
import java.util.Optional;

import com.example.peliculas.entity.Usuario;

public interface UsuarioService {
	void save(Usuario usuario);
	void delete(String email);
    List<Usuario> findAll();
	Optional<Usuario> findById(String email);
	Usuario login(String email, String password);
}
